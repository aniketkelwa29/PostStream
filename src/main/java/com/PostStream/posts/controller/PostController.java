package com.PostStream.posts.controller;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.model.Post;
import com.PostStream.posts.service.PostService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping
    private ResponseEntity<Post> createPost(@RequestBody Postdto post){

       Post createdNote =  postService.createPost(post);

       return new ResponseEntity<>(createdNote, HttpStatus.OK);
    }
    @GetMapping
    private ResponseEntity<List<Post>>getAllPost(){
        List<Post> getAll =  postService.getAllPost();
        return new ResponseEntity<>(getAll,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Post>> getPostById(@PathVariable String id){
       Optional <Post> getById =  postService.getPostById(id);

       return new ResponseEntity<>(getById,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable String id, @RequestBody Postdto dto){

        Post updatedPost =  postService.updatePost(id,dto);
        return new ResponseEntity<>(updatedPost,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable String id){
        postService.deletePost(id);
       return new ResponseEntity<>(HttpStatus.OK);
    }
}
