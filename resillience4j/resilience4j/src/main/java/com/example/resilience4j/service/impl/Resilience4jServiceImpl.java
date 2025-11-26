package com.example.resilience4j.service.impl;

import com.example.resilience4j.service.Resilience4jService;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class Resilience4jServiceImpl implements Resilience4jService {
    private final Random random = new Random();

    @Override
    @CircuitBreaker(name = "globalCB", fallbackMethod = "fallbackResponse")
    @Retry(name = "globalRetry", fallbackMethod = "fallbackResponse")
    public String getData() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Simulated failure in getData");
        }
        return "Success: Data retrieved";
    }

    @Override
    @CircuitBreaker(name = "globalCB", fallbackMethod = "fallbackResponse")
    @Retry(name = "globalRetry", fallbackMethod = "fallbackResponse")
    public String processTask() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Simulated failure in processTask");
        }
        return "Success: Task processed";
    }

    @Override
    @RateLimiter(name = "globalRL", fallbackMethod = "fallbackRateLimited")
    public String fetchLimitedResource() {
        return "Success: Resource accessed";
    }

    @Override
    @Bulkhead(name = "globalBH", fallbackMethod = "fallbackBulkhead")
    public String executeConcurrentTask() {
        try {
            TimeUnit.SECONDS.sleep(2); // Simulating long-running task
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Success: Concurrent task completed";
    }

    private String fallbackResponse(Exception e) {
        return "Fallback: Service unavailable.";
    }

    private String fallbackRateLimited(Exception e) {
        return "Fallback: Too many requests. Try again later.";
    }

    private String fallbackBulkhead(Exception e) {
        return "Fallback: System busy. Please retry.";
    }
}
