package com.example.resilience4j_demo.controller;

import com.example.resilience4j_demo.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {
    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return demoService.welcomeMessage();
    }

    @GetMapping("/hello")
    public String hello() {
        return demoService.helloMessage();
    }

    @GetMapping("/demo")
    public String demo() {
        return demoService.demoMessage();
    }
}
