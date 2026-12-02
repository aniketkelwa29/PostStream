package com.PostStream.shared.event;

public record PostPublishedEvent(
        String postId,
        String userId,
        String platform
) {}