package com.PostStream.posts.event;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component

@Data
public class PostFailedEvent {

    private final String postId;
    private final String platform;
    private final int retryCount;
    private final String errorMessage;
    private final LocalDateTime failedAt;

}
