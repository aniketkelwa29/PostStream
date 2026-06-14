package com.PostStream.posts.controller;

import com.PostStream.auth.repository.UserRepository;
import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService postService;
    @Autowired
    UserRepository userRepository;

    @PostMapping
    private ResponseEntity<Post> createPost(@RequestBody Postdto dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println(" working inside the post call");
        dto.setUserId(userRepository.findByUserName(authentication.getName()).getId());
        System.out.println(authentication.getName());
        Post createdPost = postService.createPost(dto);
        System.out.println(createdPost.toString());

        return new ResponseEntity<>(createdPost, HttpStatus.OK);
    }

    @GetMapping
    private ResponseEntity<List<Post>> getAllPost() {
        List<Post> getAll = postService.getAllPost();
        return new ResponseEntity<>(getAll, HttpStatus.OK);
    }

    @GetMapping("/id")
    public ResponseEntity<Optional<Post>> getPostById(@RequestBody Postdto dto)
    {
        Optional<Post> getById = postService.getPostById(dto.getId());

        return new ResponseEntity<>(getById, HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<Post> updatePost(@RequestBody Postdto dto, Authentication authentication)
    {
        Post updatedPost = postService.updatePost(authentication.getName(), dto);
        return new ResponseEntity<>(updatedPost, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<?> deletePost(@RequestBody Postdto dto)
    {
        postService.deletePost(dto.getId());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/deleteall")
    public ResponseEntity<?> deleteAllPost(@RequestBody Postdto dto)
    {
        if(dto.getUserId()!=null){
            postService.deleteAll();
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }
}
