package com.PostStream.posts.event;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PostCreatedEvent {

    private String postId;
    private String userId;

    private LocalDateTime createdAt;

    public PostCreatedEvent(String userId, String id, String title, String content, LocalDateTime postGenerationTime, List<String> platform) {
    }
}
