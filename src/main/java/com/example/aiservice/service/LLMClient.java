package com.example.aiservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.*;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class LLMClient {

    @Retryable(
            value = RuntimeException.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 1000)
    )
    public String callLLM(String message) {

        log.info("Calling AI...");

        // simulate delay
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // simulate failure (30% chance)
        if (Math.random() < 0.3) {
            throw new RuntimeException("AI failed");
        }

        return "Hello";
    }

    @Recover
    public String recover(RuntimeException ex, String message) {
        log.error("AI failed after retries for message: {}", message, ex);
        return "AI is down. Try later.";
    }
}