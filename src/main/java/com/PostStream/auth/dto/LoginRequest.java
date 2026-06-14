package com.PostStream.auth.dto;

import lombok.Data;

@Data
public class LoginRequest {

    String userName;
    String password;
}
