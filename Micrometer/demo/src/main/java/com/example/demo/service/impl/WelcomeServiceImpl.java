package com.example.demo.service.impl;

import com.example.demo.service.WelcomeService;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class WelcomeServiceImpl implements WelcomeService {
    private final Counter requestCounter;

    public WelcomeServiceImpl(MeterRegistry registry) {
        this.requestCounter = Counter.builder("welcome.requests").description("Count of welcome requests").register(registry);
    }

    @Override
    public String getWelcomeMessage() {
        requestCounter.increment();
        return "Welcome to ASPL company";
    }

    @Override
    public String getHelloMessage() {
        requestCounter.increment();
        return "Hello User";
    }

    @Override
    public String getDemoMessage() {
        requestCounter.increment();
        return "This is a demo app";
    }
}
