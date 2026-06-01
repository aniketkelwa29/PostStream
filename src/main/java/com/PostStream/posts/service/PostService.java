package com.PostStream.posts.service;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.exception.PostNotFoundException;
import com.PostStream.posts.mapper.PostMapper;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostMapper postMapper;

    public List<Post> getAllPost() {
        return postRepository.findAll();
    }

    public Post createPost(Postdto dto) {

        Post post = postMapper.toEntity(dto);
        if (dto.getPostTime() != null) {
            post.setPostTime(dto.getPostTime());
            System.out.println(dto.getPostTime());
        } else {
            post.setPostTime(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
        }
        return postRepository.save(post);
    }

    public Optional<Post> getPostById(String id) {
        return postRepository.findById(id);
    }

    public Post updatePost(String id, Postdto dto) {
        Post existingPost = (getPostById(id).orElseThrow(() -> new PostNotFoundException()));

        existingPost.setTitle(dto.getTitle());
        existingPost.setContent(dto.getContent());

        return postRepository.save(existingPost);
    }


    public void deletePost(String id) {
        postRepository.deleteById(id);
    }


}
