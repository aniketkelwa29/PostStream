package com.PostStream.posts.service;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.mapper.PostMapper;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import com.PostStream.posts.validator.ScheduleValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostCompletionService
{
    @Autowired
    private PostRepository postRepository;
  @Autowired
  private ScheduleValidation scheduleValidation;
    public void triggerPostGeneration(Post post)
    {
        scheduleValidation.checkSchedulerValidity(post);
        try
        {
//            System.out.println("PostGeneration Triggered : " + post.getTitle());
            post.setGeneration(true);
            post.setStatus(PostStatus.COMPLETED);
            postRepository.save(post);
        }
        catch (Exception e)
        {
            throw new RuntimeException("!! failed to create post !!");
        }
    }
}
