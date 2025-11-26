package com.example.resilience4j_ratelimiter_bulkhead.controller;

import com.example.resilience4j_ratelimiter_bulkhead.service.RatelimiterAndBulkheadService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RatelimiterAndBulkheadController {
    private final RatelimiterAndBulkheadService myService;

    public RatelimiterAndBulkheadController(RatelimiterAndBulkheadService  myService) {
        this.myService = myService;
    }

    @GetMapping("/info")
    public String fetchInfo() {
        return myService.fetchInfo();
    }

    @GetMapping("/long-task")
    public String executeLongTask() {
        return myService.executeLongTask();
    }
}
