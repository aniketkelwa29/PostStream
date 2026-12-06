package com.PostStream.analytics.controller;

import com.PostStream.analytics.dto.PostAnalyticsResponse;
import com.PostStream.analytics.service.PostAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class PostAnalyticsController {

    private final PostAnalyticsService analyticsService;

    @GetMapping("/posts")
    public PostAnalyticsResponse getPostAnalytics(Authentication authentication) {
        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String userId = authentication.getName();
        return analyticsService.getSummary(userId);
    }
}