package com.PostStream.auth.model;

import com.PostStream.posts.dto.Platform;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data

@Document(collection = "socialAccounts")
public class SocialAccount {
    @Id
    private String id;
    private String userId;
    private Platform platform;
    private String userAccountId;
    private String userName;
    private String accessToken;
    private LocalDateTime tokenExpiry;
    private boolean connected;
}
