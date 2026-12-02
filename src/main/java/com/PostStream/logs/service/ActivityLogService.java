package com.PostStream.logs.service;

import com.PostStream.logs.dto.ActivityLogResponse;
import com.PostStream.logs.model.ActivityEventType;
import com.PostStream.logs.model.ActivityLog;
import com.PostStream.logs.repository.ActivityLogRepository;

import java.time.Instant;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

@Service
public class ActivityLogService {

    private final ActivityLogRepository repository;

    public ActivityLogService(ActivityLogRepository repository) {
        this.repository = repository;
    }

    public void recordAccountEvent(
            String userId,
            String socialAccountId,
            ActivityEventType eventType
    ) {
        repository.save(new ActivityLog(
                null,
                userId,
                null,
                socialAccountId,
                eventType,
                Instant.now(),
                null,
                null
        ));
    }

    public void recordPostEvent(
            String userId,
            String postId,
            String socialAccountId,
            ActivityEventType eventType,
            Instant scheduledFor,
            Integer attemptNumber
    ) {
        repository.save(new ActivityLog(
                null,
                userId,
                postId,
                socialAccountId,
                eventType,
                Instant.now(),
                scheduledFor,
                attemptNumber
        ));
    }

    public Slice<ActivityLogResponse> getPostHistory(
            String userId,
            String postId,
            Pageable pageable
    ) {
        return repository
                .findByUserIdAndPostIdOrderByOccurredAtDescIdDesc(
                        userId, postId, pageable
                )
                .map(ActivityLogResponse::from);
    }

    public Slice<ActivityLogResponse> getAccountHistory(
            String userId,
            Pageable pageable
    ) {
        return repository
                .findByUserIdAndPostIdIsNullOrderByOccurredAtDescIdDesc(
                        userId, pageable
                )
                .map(ActivityLogResponse::from);
    }
}