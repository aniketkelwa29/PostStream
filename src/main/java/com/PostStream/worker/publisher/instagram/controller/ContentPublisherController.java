package com.PostStream.worker.publisher.instagram.controller;

import com.PostStream.worker.publisher.instagram.service.ContentPublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/publisher/instagram")
@RequiredArgsConstructor
public class ContentPublisherController {
    private final ContentPublisherService contetnPublisherService;
    @PostMapping("/publish/{postId}")
    public ResponseEntity<?>publishPost(@PathVariable String postId){
        try{
            String response = contetnPublisherService.publishPost(postId);

            return ResponseEntity.ok(Map.of("success",true,"message",response,"postId",postId));
        }
        catch(IllegalArgumentException exception){
            return ResponseEntity.badRequest().body(Map.of("success",false,"message",exception.getMessage()));

        }
        catch (IllegalStateException exception){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("success",false,"message",exception.getMessage()));


        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("success",false,"message","Failed to publish instagram post"));
        }
    }
}
