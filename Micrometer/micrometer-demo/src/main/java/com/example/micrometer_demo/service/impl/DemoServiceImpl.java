package com.example.micrometer_demo.service.impl;


import com.example.micrometer_demo.service.DemoService;
import org.springframework.stereotype.Service;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.util.Random;
@Service
public class DemoServiceImpl implements DemoService {
    private final Counter requestCounter;
    private final Random random = new Random();

    public DemoServiceImpl(MeterRegistry registry) {
        this.requestCounter = registry.counter("api.requests.total");
    }

    @Override
    @CircuitBreaker(name = "demoCircuitBreaker", fallbackMethod = "fallbackMessage")
    @RateLimiter(name = "demoRateLimiter")
    public String welcomeMessage() {
        simulateFailure();
        requestCounter.increment();
        return "Welcome to ASPL company";
    }

    @Override
    @CircuitBreaker(name = "demoCircuitBreaker", fallbackMethod = "fallbackMessage")
    @RateLimiter(name = "demoRateLimiter")
    public String helloMessage() {
        simulateFailure();
        requestCounter.increment();
        return "Hello User";
    }

    @Override
    @CircuitBreaker(name = "demoCircuitBreaker", fallbackMethod = "fallbackMessage")
    @RateLimiter(name = "demoRateLimiter")
    public String demoMessage() {
        simulateFailure();
        requestCounter.increment();
        return "This is a demo app";
    }

    private void simulateFailure() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Simulated failure");
        }
    }

    private String fallbackMessage(Exception e) {
        return "Service is temporarily unavailable. Please try again later.";
    }
}
