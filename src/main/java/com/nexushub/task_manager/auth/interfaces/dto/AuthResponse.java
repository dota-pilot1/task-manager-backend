package com.nexushub.task_manager.auth.interfaces.dto;

import com.nexushub.task_manager.auth.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class AuthResponse {
    private UserDto user;
    private String accessToken;

    @Getter
    @Builder
    @AllArgsConstructor
    public static class UserDto {
        private String id;
        private String email;
        private String name;
        private String role;

        public static UserDto from(User user) {
            return UserDto.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .name(user.getName())
                    .role(user.getRole().name().toLowerCase())
                    .build();
        }
    }
}
