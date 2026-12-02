package com.PostStream.logs.model;

public enum ActivityEventType {
    INSTAGRAM_CONNECTED("Instagram account connected."),
    INSTAGRAM_CONNECTION_FAILED("Instagram connection failed. Please try again."),
    POST_SCHEDULED("Post scheduled."),
    POST_RESCHEDULED("Post schedule updated."),
    POST_CANCELLED("Scheduled post cancelled."),
    PUBLISH_STARTED("Publishing to Instagram started."),
    PUBLISH_RETRY_SCHEDULED("QuickPost will retry publishing."),
    POST_PUBLISHED("Post published on Instagram."),
    PUBLISH_FAILED("QuickPost could not publish this post.");

    private final String message;

    ActivityEventType(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
