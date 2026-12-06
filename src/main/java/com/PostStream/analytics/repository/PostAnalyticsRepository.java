package com.PostStream.analytics.repository;

import com.PostStream.posts.model.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class PostAnalyticsRepository {

    private final MongoTemplate mongoTemplate;

    public Map<String, Long> countPostsByStatus(String userId) {
        Aggregation aggregation = Aggregation.newAggregation(
                Aggregation.match(Criteria.where("userId").is(userId)),
                Aggregation.group("status").count().as("count"),
                Aggregation.project("count")
                        .and("_id").as("status")
                        .andExclude("_id")
        );

        Map<String, Long> counts = new LinkedHashMap<>();

        for (StatusCount row : mongoTemplate
                .aggregate(aggregation, Post.class, StatusCount.class)
                .getMappedResults()) {
            String status = row.status() == null ? "UNKNOWN" : row.status();
            counts.put(status, row.count());
        }

        return counts;
    }

    public record StatusCount(String status, long count) {
    }
}