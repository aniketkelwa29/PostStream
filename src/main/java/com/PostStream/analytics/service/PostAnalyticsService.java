package com.PostStream.analytics.service;

import com.PostStream.analytics.dto.PostAnalyticsResponse;
import com.PostStream.analytics.repository.PostAnalyticsRepository;
import com.PostStream.posts.enums.PostStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PostAnalyticsService {

    private final PostAnalyticsRepository repository;

    public PostAnalyticsResponse getSummary(String userId) {
        Map<String, Long> counts = repository.countPostsByStatus(userId);
        long totalPosts = counts.values().stream()
                .mapToLong(Long::longValue)
                .sum();

        return new PostAnalyticsResponse(
                totalPosts,
                counts.getOrDefault(PostStatus.PENDING.name(), 0L),
                counts.getOrDefault(PostStatus.COMPLETED.name(), 0L),
                Map.copyOf(counts)
        );
    }
}