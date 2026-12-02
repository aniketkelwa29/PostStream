package com.PostStream.logs.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
@Document(collection = "activity_logs")
public record ActivityLog(@Id String id,
                          String userId,
                          String postId,
                          String socialAccountId,
                          ActivityEventType eventType,
                          Instant occurredAt,
                          Instant scheduledFor,
                          Integer attemptNumber) {
}
