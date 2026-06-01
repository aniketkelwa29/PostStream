package com.PostStream.posts.repository;

import com.PostStream.posts.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PostRepository extends MongoRepository<Post,String>{
    List<Post> findByPostGenerationTimeBeforeGeneationFalse(LocalDateTime time);
}
