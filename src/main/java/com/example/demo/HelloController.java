package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @Value("${GREETING:Bonjour}")
    private String greeting;

    @GetMapping("/hello")
    public String hello() {
        return GreetingMessages.hello();
    }

    @GetMapping("/greet")
    public String greet() {
        return GreetingMessages.greet(greeting);
    }
}
