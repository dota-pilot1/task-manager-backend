package com.nexushub.task_manager.test.interfaces.api;

import com.nexushub.task_manager.test.application.HelloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test/hello")
@RequiredArgsConstructor
@Tag(name = "Test", description = "테스트용 Hello World API")
public class HelloController {

    private final HelloService helloService;

    @Operation(summary = "Hello World", description = "간단한 인사 메시지를 반환합니다")
    @GetMapping
    public String hello(@RequestParam(defaultValue = "World") String name) {
        return helloService.greet(name);
    }
}
