package com.PostStream.analytics.dto;

import java.util.Map;

public record PostAnalyticsResponse(long totalPosts,
                                    long pendingPosts,
                                    long publishedPosts,
                                    Map<String,Long> byStatus)
{

}
