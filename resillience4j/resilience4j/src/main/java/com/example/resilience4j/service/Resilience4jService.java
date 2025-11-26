package com.example.resilience4j.service;

public interface Resilience4jService {
    String getData();
    String processTask();
    String fetchLimitedResource();
    String executeConcurrentTask();

}
