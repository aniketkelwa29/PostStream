package com.PostStream.queue.consumer;

import com.PostStream.queue.payload.PublishPostPayload;
import com.PostStream.queue.topics.QueueTopics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class QueueConsumer {

    @Autowired
    private RedisTemplate<String, PublishPostPayload> redisTemplate;

    @Scheduled(fixedRate = 5000)
    public void consume() {

        PublishPostPayload payload =
                redisTemplate.opsForList()
                        .leftPop(
                                QueueTopics.PUBLISH_QUEUE
                        );

        if (payload == null) {
            return;
        }

            System.out.println(
                    "Publishing Post : "
                            + payload.getPostId()
            );

        // Future:
        // InstagramService.publish(payload);
        // FacebookService.publish(payload);
    }
}/*
 * QueueConsumer continuously monitors Redis queues
 * for pending publishing jobs.
 *
 * Responsibilities:
 * 1. Reads jobs from Redis.
 * 2. Removes jobs from the queue.
 * 3. Sends jobs for actual publishing.
 *
 * Flow:
 * Redis Queue
 *      ↓
 * QueueConsumer
 *      ↓
 * Publishing Service
 *
 * The Consumer acts as a worker that processes
 * background tasks independently of the Scheduler.
 */