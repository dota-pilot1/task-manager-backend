package com.nexushub.task_manager.auth.application;

import com.nexushub.task_manager.auth.domain.User;
import com.nexushub.task_manager.auth.infrastructure.UserRepository;
import com.nexushub.task_manager.auth.interfaces.dto.AuthResponse;
import com.nexushub.task_manager.auth.interfaces.dto.LoginRequest;
import com.nexushub.task_manager.auth.interfaces.dto.SignupRequest;
import com.nexushub.task_manager.auth.interfaces.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional
    public AuthResponse signup(SignupRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        // Create new user
        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(User.Role.USER)
                .build();

        User savedUser = userRepository.save(user);

        // Generate JWT token
        String token = jwtTokenProvider.createToken(savedUser.getId(), savedUser.getEmail());

        return AuthResponse.builder()
                .user(AuthResponse.UserDto.from(savedUser))
                .accessToken(token)
                .build();
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        // Validate password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        // Generate JWT token
        String token = jwtTokenProvider.createToken(user.getId(), user.getEmail());

        return AuthResponse.builder()
                .user(AuthResponse.UserDto.from(user))
                .accessToken(token)
                .build();
    }

    @Transactional(readOnly = true)
    public UserResponse getProfile(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return UserResponse.from(user);
    }
}
