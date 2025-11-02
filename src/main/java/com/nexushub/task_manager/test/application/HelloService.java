package com.nexushub.task_manager.test.application;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
