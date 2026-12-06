package com.PostStream.worker.deadletter;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "failed_publish_jobs")
public record FailedPublishJob(
        @Id String jobId,
        String postId,
        String userId,
        int attemptNumber,
        String reasonCode,
        Instant failedAt
) {
}