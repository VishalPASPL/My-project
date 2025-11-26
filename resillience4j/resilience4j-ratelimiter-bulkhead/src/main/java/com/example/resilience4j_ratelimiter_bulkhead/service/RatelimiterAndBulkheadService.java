package com.example.resilience4j_ratelimiter_bulkhead.service;

public interface RatelimiterAndBulkheadService {

    String fetchInfo();
    String executeLongTask();

}
