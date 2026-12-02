package com.PostStream.logs.dto;

import com.PostStream.logs.model.ActivityEventType;
import com.PostStream.logs.model.ActivityLog;

import java.time.Instant;

public record ActivityLogResponse(
        String id,
        String postId,
        String socialAccountId,
        ActivityEventType eventType,
        String message,
        Instant occurredAt,
        Instant scheduledFor,
        Integer attemptNumber
) {
    public static ActivityLogResponse from(ActivityLog log) {
        return new ActivityLogResponse(
                log.id(),
                log.postId(),
                log.socialAccountId(),
                log.eventType(),
                log.eventType().getMessage(),
                log.occurredAt(),
                log.scheduledFor(),
                log.attemptNumber()
        );
    }
}