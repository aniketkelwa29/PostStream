package com.PostStream.logs.repository;

import com.PostStream.logs.model.ActivityLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityLogRepository extends MongoRepository<ActivityLog, String> {

    Slice<ActivityLog> findByUserIdAndPostIdOrderByOccurredAtDescIdDesc(
            String userId,
            String postId,
            Pageable pageable
    );

    Slice<ActivityLog> findByUserIdAndPostIdIsNullOrderByOccurredAtDescIdDesc(
            String userId,
            Pageable pageable
    );
}
