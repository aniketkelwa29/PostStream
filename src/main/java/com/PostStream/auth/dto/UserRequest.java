package com.PostStream.auth.dto;

import com.PostStream.auth.model.Role;
import com.PostStream.posts.model.Post;
import lombok.Data;

import java.util.List;

@Data
public class UserRequest {
  private  String id;
  private String userName;
    private String password;
    private String emailId;
    private Role role;

    private List<Post> post;
}
