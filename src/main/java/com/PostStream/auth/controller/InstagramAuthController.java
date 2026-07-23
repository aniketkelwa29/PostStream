package com.PostStream.auth.controller;

import com.PostStream.auth.model.User;
import com.PostStream.auth.repository.UserRepository;
import com.PostStream.auth.service.CurrentUserService;
import com.PostStream.auth.service.InstagramAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth/instagram")
public class InstagramAuthController {

    @Autowired
    private InstagramAuthService instagramAuthService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CurrentUserService currentUserService;

    @GetMapping("/login")
    public ResponseEntity<Void> login() {
        User user = currentUserService.getCurrentUser();
        String authUrl = instagramAuthService.generateAuthorizationUrl(user.getId());

        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, authUrl)
                .build();
    }

    @GetMapping("/callback")
    public ResponseEntity<String> callback(
            @RequestParam String code,
            @RequestParam String state) {

        instagramAuthService.exchangeCodeForAccessToken(code, state);

        return ResponseEntity.ok("Instagram Account Connected Successfully.");
    }

    @GetMapping("/refresh")
    public ResponseEntity<?>refreshToken(Authentication authentication){
        String userName = authentication.getName();
        instagramAuthService.refreshToken(userName);

        return ResponseEntity.ok("Instagram token refreshed successfully");
    }
}