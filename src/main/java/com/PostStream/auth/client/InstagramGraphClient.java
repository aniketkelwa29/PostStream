package com.PostStream.auth.client;

import com.PostStream.auth.model.InstagramProperties;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.connector.Request;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
@Data
@Component
@RequiredArgsConstructor
public class InstagramGraphClient {
    private final WebClient webClient;
    private final InstagramProperties properties;

    public String buildGraphUrl(String path) {
        String normalizedPath = path.startsWith("/") ? path.substring(1) : path;

        return properties.getGraphBaseUrl() + "/" + properties.getApiVersion() + "/" + normalizedPath;
    }

    public WebClient.RequestHeadersSpec<?> get
            (WebClient.RequestHeadersSpec<?> request,
             String accessToken) {

        return request.header
                (HttpHeaders.AUTHORIZATION,
                        "Bearer" + accessToken);
    }


}