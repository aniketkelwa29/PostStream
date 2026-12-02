package com.PostStream.posts.repository;

import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PostRepository extends MongoRepository<Post,String>{
    List<Post> findByPostGenerationTimeBeforeAndGenerationFalse(
            LocalDateTime time
    );
//    Optional<Post> findByUserId(String userId);
List<Post> findByStatusAndPostGenerationTimeLessThanEqual(
        PostStatus status,
        LocalDateTime postGenerationTime
);
}

