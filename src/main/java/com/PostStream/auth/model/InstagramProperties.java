package com.PostStream.auth.model;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "instagram")
public class InstagramProperties{

    private String clientId;
    private String clientSecret;

    private String authUrl;
    private String redirectUri;
    private String authTokenUrl;

    private String graphBaseUrl;
    private String apiVersion;
    private String scope;
}
