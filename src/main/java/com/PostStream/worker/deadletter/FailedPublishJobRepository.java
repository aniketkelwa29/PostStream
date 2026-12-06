package com.PostStream.worker.deadletter;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface FailedPublishJobRepository
        extends MongoRepository<FailedPublishJob, String> {
}