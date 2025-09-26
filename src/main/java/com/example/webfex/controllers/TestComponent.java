package com.example.webfex.controllers;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TestComponent {


    // call this method every 15 seconds
    @Scheduled(fixedRate = 5000)
    @Async
    public void test() {
        System.out.println("Test Component");
    }
}
