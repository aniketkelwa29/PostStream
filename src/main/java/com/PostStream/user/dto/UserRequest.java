package com.PostStream.user.dto;

import com.PostStream.user.model.Role;
import lombok.Data;

@Data
public class UserRequest {
  private  String id;
  private String userName;
    private String password;
    private String emailId;
    private Role role;
}
