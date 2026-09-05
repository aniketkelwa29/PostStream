package com.PostStream.auth.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "instagram_accounts")
@Data
public class InstagramAccount {
    @Id
    private String id;

    private String userId;

    private String instagramUserId;
    private String username;

    private String accessToken;

    private Long expiresIn;
    private LocalDateTime connectedAt;
}
