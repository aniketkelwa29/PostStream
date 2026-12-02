package com.PostStream.worker.executor;

import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import com.PostStream.worker.publisher.instagram.service.ContentPublisherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostPublishingWorker {
    private final PostRepository postRepository;
    private final ContentPublisherService contentPublisherService;

    public void processDuePosts(){
        LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
        List<Post> duePosts = postRepository.findByStatusAndPostGenerationTimeLessThanEqual(PostStatus.PENDING,currentTime);

        if(duePosts.isEmpty()){
            log.info("No scheduled posts are due for publishing.");
  return;
        }
        log.info("Found {} posts ready for publishing :  ",duePosts.size());
        for(Post post : duePosts){
            try{
                contentPublisherService.publishPost(post.getId());
                log.info("Successfully published post : {}",post.getId());
            } catch (Exception e) {
                log.error("Failed to publish post : {}. Reason : {}",post.getId(),e.getMessage(),e);
            }
        }
    }

}
