package com.PostStream.worker.retry;

import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@Component
public class PublishRetryPolicy {

    private static final int MAX_ATTEMPTS = 3;

    public Optional<Instant> nextAttemptAt(
            int failedAttempt,
            boolean safeToRetry,
            Instant failedAt
    ) {
        if (failedAttempt < 1) {
            throw new IllegalArgumentException("Attempt numbers start at 1");
        }

        if (!safeToRetry || failedAttempt >= MAX_ATTEMPTS) {
            return Optional.empty();
        }

        Duration delay = failedAttempt == 1
                ? Duration.ofSeconds(30)
                : Duration.ofMinutes(2);

        return Optional.of(failedAt.plus(delay));
    }
}