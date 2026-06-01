package com.PostStream.posts.model;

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
    @Id
   private  String id;
   private  String title;
   private  String content;
   private List<String> mediaUrls;
   @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
   private  LocalDateTime postTime ;
private boolean complete;

    private PostStatus status ;
}
