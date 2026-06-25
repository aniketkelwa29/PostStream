    package com.PostStream.posts.dto;
    import com.PostStream.auth.model.User;
    import com.PostStream.posts.enums.PostStatus;
    import com.PostStream.posts.model.Post;
    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.NotNull;
    import lombok.Data;
    import org.springframework.data.annotation.Id;

    import java.time.LocalDateTime;
    import java.util.List;

    @Data
    public class Postdto {

        @Id
        private String id;
        @NotBlank(message = "title cannot be empty")
       private  String title;
        @NotBlank(message =  "content cannot be empty")
      private  String content;
       private LocalDateTime postGenerationTime ;
       private String userId;
       private boolean Generation = false;
    private PostStatus postStatus;
       @NotNull
       private List<String> mediaUrls;
        @NotNull
        private List<String>platform;

    }
