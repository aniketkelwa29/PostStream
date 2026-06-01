package com.PostStream.posts.event;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Data
public class PostCreatedEvent {

    private String postId;
    private String userId;

    private LocalDateTime createdAt;

}
