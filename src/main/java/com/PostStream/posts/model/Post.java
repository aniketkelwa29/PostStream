package com.PostStream.posts.model;

import com.PostStream.auth.model.User;
import com.PostStream.posts.enums.PostStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "posts")
public class Post {
    private String userId ;
    @Id
   private  String id;
   private  String title;
   private  String content;
   private List<String> mediaUrls;
   @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
   private  LocalDateTime postGenerationTime ;
private boolean generation = false;
    private PostStatus status ;
    private List<String>platform ;
}
