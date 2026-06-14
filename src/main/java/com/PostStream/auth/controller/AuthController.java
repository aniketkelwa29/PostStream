package com.PostStream.auth.controller;

import com.PostStream.auth.dto.LoginRequest;
import com.PostStream.auth.jwtsecurity.JwtUtil;
import com.PostStream.auth.model.User;
import com.PostStream.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest){
      User user =   userService.getUserCreds(loginRequest.getUserName());

      if(passwordEncoder.matches(loginRequest.getPassword(),user.getPassword()))
      {
          String bearerToken = jwtUtil.generateToken(loginRequest.getUserName());

          return ResponseEntity.ok(Map.of("token",bearerToken)) ;

      }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);

    }

    
}
