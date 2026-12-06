package com.PostStream.auth.client;

import com.PostStream.auth.dto.AccessTokenResponse;
import com.PostStream.auth.dto.InstagramProfileResponse;
import com.PostStream.auth.dto.LongLivedTokenResponse;
import com.PostStream.auth.model.InstagramProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;
import java.util.Objects;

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
    public LongLivedTokenResponse exchangeForLongLivedToken(String shortLivedToken) {
        String exchangeUrl = properties.getGraphBaseUrl()
                + "/access_token?grant_type=ig_exchange_token"
                + "&client_secret={clientSecret}"
                + "&access_token={accessToken}";

        return webClient.get()
                .uri(exchangeUrl, properties.getClientSecret(), shortLivedToken)
                .retrieve()
                .bodyToMono(LongLivedTokenResponse.class)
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
    public String createImageContainer(String instagramUserId,String imageUrl,String caption,String accessToken){
Map<String,Object> response = webClient.post().uri(buildGraphUrl(instagramUserId+"/media")).
        contentType(MediaType.APPLICATION_FORM_URLENCODED).
        body(BodyInserters.fromFormData("image_url",imageUrl).
                with("caption",caption == null ?"":caption).with("access_token",accessToken)
                ).retrieve().bodyToMono( new org.springframework.core.ParameterizedTypeReference<
                Map<String, Object>>() {}).block();
    return extractId(response,"container");
    }

    public String createReelContainer(String instagramUserId,String videoUrl,String caption,String accessToken){
        Map<String,Object>response = webClient.post().
                uri(buildGraphUrl(instagramUserId+"/media")).contentType(MediaType.APPLICATION_FORM_URLENCODED).body(BodyInserters.fromFormData("media_type","REELS").with("video_url",videoUrl).with("caption",caption).with("access_token",accessToken)).retrieve().bodyToMono(new org.springframework.core.ParameterizedTypeReference<Map<String ,Object>>() {}).block();
        return extractId(response,"Reel Container");
    }
    public String getContainerStatus(String containerId,String accessToken){
        Map<String,Object>response = webClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path(buildGraphUrl(containerId)).
                                queryParam("fields","status_code,status").
                                queryParam("access_token",accessToken)
                                .build()
                ).retrieve().bodyToMono(new org.springframework.core.ParameterizedTypeReference<Map<String,Object>>(){})
                .block();
        if(response == null ||response.get("status_code") == null){
            throw new IllegalStateException("Instagram didi not return a container status ");

        }
       return response.get("status_code").toString();
    }
    public String publishContainer(String instagramUserId,String containerId,String accessToken){
        Map<String ,Object>response = webClient.post()
                .uri(buildGraphUrl(instagramUserId+"/media_publish")).contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData("creation_id",containerId)
                        .with("access_token",accessToken))
                .retrieve()
                .bodyToMono(
new org.springframework.core.ParameterizedTypeReference<Map<String,Object>>(){}).block();
             return extractId(response,"published media");
    }
    private String extractId(Map<String,Object>response,String description){
        if(response == null || response.get("id")==null){
            throw new IllegalStateException("Instagram did not return a id for the "+description+".");
        }
        return Objects.toString(response.get("id"));
    }

}
