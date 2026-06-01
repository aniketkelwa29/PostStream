package com.PostStream.posts.service;

import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class PostCompletionService
{

    @Autowired
    private PostRepository postRepository;

    public void triggerPostGeneration(Post post)
    {
        try
        {
            System.out.println("PostGeneration Triggered : " + post.getTitle());

            post.setComplete(true);
            post.setStatus(PostStatus.COMPLETED);
            postRepository.save(post);
        }
        catch (Exception e)
        {
            throw new RuntimeException("!! failed to create post !!");
        }
    }
}
