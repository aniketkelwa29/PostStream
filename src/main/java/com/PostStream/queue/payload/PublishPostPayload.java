package com.PostStream.queue.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublishPostPayload {

    private String postId;

    private String title;

    private String content;

    private List<String> platforms;
}

/*
 * PublishPostPayload represents the data that travels through
 * the Redis queue.
 *
 * It contains all information required by the Consumer
 * to publish a post on social media platforms.
 *
 * Flow:
 * Scheduler
 *      ↓
 * Payload Creation
 *      ↓
 * Producer
 *      ↓
 * Redis Queue
 *      ↓
 * Consumer
 */