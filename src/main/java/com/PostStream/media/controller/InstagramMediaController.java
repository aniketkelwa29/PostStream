package com.PostStream.media.controller;

import com.PostStream.media.service.CloudinaryStorageService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/media")
public class InstagramMediaController {

    private final CloudinaryStorageService cloudinaryStorageService;
       @PostMapping(value = "/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadMedia(@RequestParam("file")MultipartFile file){
           try{
               String mediaUrl = cloudinaryStorageService.uploads(file);
               return ResponseEntity.ok(Map.of("message","media uploaded successfully","mediaUrl",mediaUrl));
           } catch (Exception e) {
                   return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error","failed to upload media"));
           }

       }

}
