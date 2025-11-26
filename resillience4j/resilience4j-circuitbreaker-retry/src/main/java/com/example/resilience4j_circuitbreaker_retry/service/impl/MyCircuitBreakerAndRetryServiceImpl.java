package com.example.resilience4j_circuitbreaker_retry.service.impl;

import com.example.resilience4j_circuitbreaker_retry.service.MyCircuitBreakerAndRetryService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MyCircuitBreakerAndRetryServiceImpl implements MyCircuitBreakerAndRetryService {

    private final Random random = new Random();

    @Override
    @CircuitBreaker(name = "apiCircuitBreaker", fallbackMethod = "fallbackData")
    @Retry(name = "apiRetry", fallbackMethod = "fallbackData")
    public String getData() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Simulated failure");
        }
        return "Success: Data retrieved";
    }

    @Override
    @CircuitBreaker(name = "apiCircuitBreaker", fallbackMethod = "fallbackTask")
    @Retry(name = "apiRetry", fallbackMethod = "fallbackTask")
    public String processTask() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Task failed");
        }
        return "Success: Task processed";
    }

    private String fallbackData(Exception e) {
        return "Fallback: Unable to fetch data.";
    }

    private String fallbackTask(Exception e) {
        return "Fallback: Task processing failed.";
    }

}
