package com.example.demo;

public final class GreetingMessages {
    private GreetingMessages() {}

    public static String hello() {
        return greet("Bonjour");
    }

    public static String greet(String greeting) {
        return greeting + " depuis Spring Boot!";
    }
}
