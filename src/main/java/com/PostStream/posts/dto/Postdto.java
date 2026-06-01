package com.PostStream.posts.dto;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Postdto {

   private  String title;
  private  String content;
   private LocalDateTime postTime ;

   private List<String> mediaUrls;

}
