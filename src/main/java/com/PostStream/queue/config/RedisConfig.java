package com.PostStream.queue.config;

import com.PostStream.queue.payload.PublishPostPayload;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, PublishPostPayload> redisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, PublishPostPayload> template =
                new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        template.setKeySerializer(new StringRedisSerializer());

        template.setValueSerializer(
                new GenericJackson2JsonRedisSerializer()
        );

        template.setHashKeySerializer(
                new StringRedisSerializer()
        );

        template.setHashValueSerializer(
                new GenericJackson2JsonRedisSerializer()
        );

        template.afterPropertiesSet();

        return template;
    }
}
/*
 * RedisConfig is responsible for configuring Redis integration
 * for the application.
 *
 * Responsibilities:
 * 1. Creates the RedisTemplate bean.
 * 2. Configures the connection between Spring Boot and Redis.
 * 3. Defines serializers used to convert Java objects into JSON
 *    before storing them in Redis and vice versa.
 *
 * This configuration allows Producers and Consumers to communicate
 * through Redis queues.
 */