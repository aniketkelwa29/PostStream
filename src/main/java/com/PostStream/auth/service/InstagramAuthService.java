package com.PostStream.auth.service;

import com.PostStream.auth.client.InstagramGraphClient;
import com.PostStream.auth.dto.AccessTokenResponse;
import com.PostStream.auth.model.InstagramProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriBuilder;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
public class InstagramAuthService {
    private final InstagramProperties properties;
    private final InstagramGraphClient instagramGraphClient;

    public String getAuthorizationUrl(String state) {
        return UriComponentsBuilder.fromHttpUrl("https://www.facebook.com/"
                        + properties.getApiVersion() + "dialogue/oauth")
                .queryParam("client_id", properties.getClientId())
                .queryParam("redirect_uri", properties.getRedirectUri())
                .queryParam("scope",
                        String.join(",", "instagram_basic", "instagram_content_publish", "pages_show_list", "pages_read_engagement"))
                .queryParam("state", state).toUriString();
    }

    public AccessTokenResponse exchangeCodeForAccessToken(String authorizationCode) {

        return instagramGraphClient.getWebClient()
                .get().uri(uriBuilder ->
                        uriBuilder.scheme("https")
                                .host("graph.facebook.com")
                                .path("/" + properties.getApiVersion() + "oauth/access_token")
                                .queryParam("client_id", properties.getClientId())
                                .queryParam("client_secret", properties.getClientSecret())
                                .queryParam("redirect_uri", properties.getRedirectUri())
                                .queryParam("code", authorizationCode)
                                .build())
                .retrieve()
                .bodyToMono(AccessTokenResponse.class)
                .block();
    }
    
}