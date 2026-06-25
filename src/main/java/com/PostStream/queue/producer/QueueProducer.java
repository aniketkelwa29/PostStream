package com.PostStream.queue.producer;

import com.PostStream.queue.payload.PublishPostPayload;
import com.PostStream.queue.topics.QueueTopics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class QueueProducer {

    @Autowired
    private RedisTemplate<String, PublishPostPayload> redisTemplate;

    public void sendToPublishQueue(
            PublishPostPayload payload) {

        redisTemplate.opsForList()
                .rightPush(
                        QueueTopics.PUBLISH_QUEUE,
                        payload
                );
    }
}

/*
 * QueueProducer is responsible for sending jobs
 * to the Redis queue.
 *
 * Responsibilities:
 * 1. Receives publishing tasks from the Scheduler.
 * 2. Pushes tasks into the Redis queue.
 * 3. Does not process jobs itself.
 *
 * Flow:
 * Scheduler
 *      ↓
 * QueueProducer
 *      ↓
 * Redis Queue
 *
 * This helps decouple scheduling from actual publishing.
 */