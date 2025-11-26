package com.example.resilience4j_ratelimiter_bulkhead.service.impl;

import com.example.resilience4j_ratelimiter_bulkhead.service.RatelimiterAndBulkheadService;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RatelimiterAndBulkheadServiceImpl implements RatelimiterAndBulkheadService {

    @Override
    @RateLimiter(name = "apiRateLimiter", fallbackMethod = "fallbackInfo")
    public String fetchInfo() {
        return "Success: Info retrieved";
    }

    @Override
    @Bulkhead(name = "apiBulkhead", fallbackMethod = "fallbackLongTask")
    public String executeLongTask() {
        try {
            TimeUnit.SECONDS.sleep(3); // Simulating long task
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Success: Long task completed";
    }

    private String fallbackInfo(Exception e) {
        return "Fallback: Too many requests. Try again later.";
    }

    private String fallbackLongTask(Exception e) {
        return "Fallback: System is busy. Please retry.";
    }

}
