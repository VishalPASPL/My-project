package com.example.demo.controller;

import com.example.demo.service.WelcomeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomeController {
    private final WelcomeService welcomeService;

    public WelcomeController(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return welcomeService.getWelcomeMessage();
    }

    @GetMapping("/hello")
    public String hello() {
        return welcomeService.getHelloMessage();
    }

    @GetMapping("/demo")
    public String demo() {
        return welcomeService.getDemoMessage();
    }
}
