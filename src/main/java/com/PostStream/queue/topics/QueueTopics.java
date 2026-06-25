package com.PostStream.queue.topics;

public final class QueueTopics {

    private QueueTopics() {}

    public static final String PUBLISH_QUEUE =
            "publish_queue";

    public static final String RETRY_QUEUE =
            "retry_queue";

    public static final String NOTIFICATION_QUEUE =
            "notification_queue";
}

/*
 * QueueTopics contains all queue names used in the application.
 *
 * Purpose:
 * 1. Prevents hardcoded queue names.
 * 2. Provides a centralized location for managing Redis queues.
 * 3. Makes queue names reusable across Producers and Consumers.
 *
 * Examples:
 * publish_queue
 * retry_queue
 * notification_queue
 */