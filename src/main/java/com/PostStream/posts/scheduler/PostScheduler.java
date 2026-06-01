package com.PostStream.posts.scheduler;

import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import com.PostStream.posts.service.PostCompletionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class PostScheduler {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostCompletionService postCompletionService;

    @Scheduled(fixedRate = 60000)
    public void checkPostCompletion(){
   List<Post> post = postRepository.findByPostGenerationTimeBeforeGeneationFalse(LocalDateTime.now());

   for (Post post1 : post){
       postCompletionService.triggerPostGeneration(post1);
   }
    }
}
