package com.PostStream.posts.service;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.exception.PostNotFoundException;
import com.PostStream.posts.mapper.PostMapper;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import com.PostStream.posts.validator.PlatformValidation;
import com.PostStream.posts.validator.PostValidator;
import com.PostStream.posts.validator.ScheduleValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

      @Autowired
      private PostRepository postRepository;
      @Autowired
      private PostMapper postMapper;
      @Autowired
      private PostValidator postValidator;
      @Autowired
      private PlatformValidation platformValidation;
      @Autowired
      private ScheduleValidation scheduleValidation;

    public List<Post> getAllPost()
    {
        return postRepository.findAll();
    }

    public Post createPost(Postdto postdto)
    {
           postValidator.checkPostValidity(postdto);
           platformValidation.checkPlatformValidity(postdto);
           scheduleValidation.checkSchedulerValidity(postdto);
        if (postdto.getPostStatus() == null)
        {
            postdto.setPostStatus(PostStatus.PENDING);
        }
        Post post = postMapper.toEntity(postdto);

        if (postdto.getPostGenerationTime() != null)
        {
            post.setPostGenerationTime(postdto.getPostGenerationTime());
        }
        else
        {
            post.setPostGenerationTime(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
        }

        Post savedPost = postRepository.save(post);

        return savedPost;
    }

    public Optional<Post> getPostById(String id)
    {

        return postRepository.findById(id);
    }

    public Post updatePost(String userId, Postdto dto)
    {
        Post existingPost = (getPostById(userId).orElseThrow(() -> new PostNotFoundException()));

        existingPost.setTitle(dto.getTitle());
        existingPost.setContent(dto.getContent());

        return postRepository.save(existingPost);
    }

    public void deletePost(String id)
    {
        postRepository.deleteById(id);

    }
    public void deleteAll()
    {
        postRepository.deleteAll();
    }
    public Post updatePostStatus(String postId,PostStatus status){
Post post = postRepository.findById(postId).orElseThrow(()->new PostNotFoundException());
post.setStatus(status);
return postRepository.save(post);
    }
}