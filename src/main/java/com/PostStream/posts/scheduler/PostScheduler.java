package com.PostStream.posts.scheduler;

import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import com.PostStream.posts.service.PostCompletionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PostScheduler {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostCompletionService postCompletionService;

    /*
     * Runs every minute and checks whether
     * any scheduled post is ready for publishing.
     *
     * If a post is ready:
     *      PostCompletionService is triggered.
     */
    @Scheduled(fixedRate = 60000)
    public void checkPostCompletion() {

        List<Post> posts =
                postRepository
                        .findByPostGenerationTimeBeforeAndGenerationFalse(
                                LocalDateTime.now()
                        );

        for (Post post : posts) {

            postCompletionService
                    .triggerPostGeneration(post);

        }
    }
}