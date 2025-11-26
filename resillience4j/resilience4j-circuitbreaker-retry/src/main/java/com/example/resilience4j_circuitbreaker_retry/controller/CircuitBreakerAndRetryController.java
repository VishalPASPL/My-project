package com.example.resilience4j_circuitbreaker_retry.controller;

import com.example.resilience4j_circuitbreaker_retry.service.MyCircuitBreakerAndRetryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CircuitBreakerAndRetryController {
    private final MyCircuitBreakerAndRetryService myService;

    public CircuitBreakerAndRetryController(MyCircuitBreakerAndRetryService myService) {
        this.myService = myService;
    }

    @GetMapping("/data")
    public String fetchData() {
        return myService.getData();
    }

    @GetMapping("/task")
    public String executeTask() {
        return myService.processTask();
    }

}
