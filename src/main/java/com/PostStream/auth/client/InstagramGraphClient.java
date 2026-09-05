package com.PostStream.auth.client;

import com.PostStream.auth.dto.AccessTokenResponse;
import com.PostStream.auth.dto.InstagramProfileResponse;
import com.PostStream.auth.dto.LongLivedTokenResponse;
import com.PostStream.auth.model.InstagramProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class InstagramGraphClient {

    private final WebClient webClient;
    private final InstagramProperties properties;

    public String buildGraphUrl(String path) {

        String normalizedPath = path.startsWith("/")
                ? path.substring(1)
                : path;

        return properties.getGraphBaseUrl()
                + "/"
                + properties.getApiVersion()
                + "/"
                + normalizedPath;
    }

    public WebClient.RequestHeadersSpec<?> addAccessToken(
            WebClient.RequestHeadersSpec<?> request,
            String accessToken
    ) {

        return request.header(
                HttpHeaders.AUTHORIZATION,
                "Bearer " + accessToken
        );
    }

    public AccessTokenResponse exchangeAuthorizationCode(String code) {

        return webClient
                .post()
                .uri(properties.getAuthTokenUrl())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(
                        BodyInserters
                                .fromFormData(
                                        "client_id",
                                        properties.getClientId()
                                )
                                .with(
                                        "client_secret",
                                        properties.getClientSecret()
                                )
                                .with(
                                        "grant_type",
                                        "authorization_code"
                                )
                                .with(
                                        "redirect_uri",
                                        properties.getRedirectUri()
                                )
                                .with(
                                        "code",
                                        code
                                )
                )
                .retrieve()
                .bodyToMono(AccessTokenResponse.class)
                .block();
    }

    public InstagramProfileResponse getProfile(
            String accessToken
    ) {

        return webClient
                .get()
                .uri(
                        buildGraphUrl("me")
                                + "?fields=id,username"
                )
                .header(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + accessToken
                )
                .retrieve()
                .bodyToMono(InstagramProfileResponse.class)
                .block();
    }

    public LongLivedTokenResponse refreshAccessToken(
            String accessToken
    ) {

        return webClient
                .get()
                .uri(uriBuilder ->
                        uriBuilder
                                .path("/refresh_access_token")
                                .queryParam(
                                        "grant_type",
                                        "ig_refresh_token"
                                )
                                .queryParam(
                                        "access_token",
                                        accessToken
                                )
                                .build()
                )
                .retrieve()
                .bodyToMono(LongLivedTokenResponse.class)
                .block();
    }
}