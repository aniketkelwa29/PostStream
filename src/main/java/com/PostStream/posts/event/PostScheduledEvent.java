package com.PostStream.posts.event;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Data
public class PostScheduledEvent {

    private final  String userId;
    private final String postId;

    private final  LocalDateTime scheduledAt;

    private final List<String> platforms;

}
