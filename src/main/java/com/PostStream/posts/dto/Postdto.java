package com.PostStream.posts.dto;
import com.PostStream.auth.model.User;
import com.PostStream.posts.enums.PostStatus;
import com.PostStream.posts.model.Post;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class Postdto {

    @Id
    private String id;
   private  String title;
  private  String content;
   private LocalDateTime postGenerationTime ;
   private String userId;
   private boolean Generation = false;
private PostStatus postStatus;
   private List<String> mediaUrls;
   private List<String>platform;

}
