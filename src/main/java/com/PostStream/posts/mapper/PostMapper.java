package com.PostStream.posts.mapper;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.model.Post;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {

    public Post toEntity(Postdto dto){

        Post post = new Post();
        post.setId(dto.getId());
        post.setTitle(dto.getTitle());
        post.setUserId(dto.getUserId());
        post.setContent(dto.getContent());
        post.setMediaUrls(dto.getMediaUrls());
        post.setStatus(dto.getPostStatus());
        return post;
    }
}
