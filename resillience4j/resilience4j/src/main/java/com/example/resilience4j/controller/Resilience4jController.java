package com.example.resilience4j.controller;

import com.example.resilience4j.service.Resilience4jService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Resilience4jController {
    private final Resilience4jService myService;

    public Resilience4jController(Resilience4jService myService) {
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

    @GetMapping("/limited")
    public String limitedResource() {
        return myService.fetchLimitedResource();
    }

    @GetMapping("/bulkhead")
    public String concurrentTask() {
        return myService.executeConcurrentTask();
    }

}
