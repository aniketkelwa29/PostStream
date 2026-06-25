package com.PostStream.posts.service;

import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import com.PostStream.queue.payload.PublishPostPayload;
import com.PostStream.queue.producer.QueueProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostCompletionService {

    @Autowired
    private QueueProducer queueProducer;

    @Autowired
    private PostRepository postRepository;

    public void triggerPostGeneration(
            Post post) {

        PublishPostPayload payload =
                new PublishPostPayload();

        payload.setPostId(post.getId());
        payload.setTitle(post.getTitle());
        payload.setContent(post.getContent());
        payload.setPlatforms(post.getPlatform());

        queueProducer.sendToPublishQueue(
                payload
        );

        post.setStatus(
                PostStatus.COMPLETED
        );

        postRepository.save(post);
    }
}

/*
 * PostCompletionService handles posts whose scheduled
 * execution time has been reached.
 *
 * Responsibilities:
 * 1. Creates a PublishPostPayload.
 * 2. Sends the payload to QueueProducer.
 * 3. Updates the post status.
 *
 * It acts as a bridge between the Scheduler
 * and the Queue System.
 */