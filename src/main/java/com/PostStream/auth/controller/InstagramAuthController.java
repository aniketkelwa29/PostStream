package com.PostStream.auth.controller;

import com.PostStream.auth.model.User;
import com.PostStream.auth.service.CurrentUserService;
import com.PostStream.auth.service.InstagramAuthService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/instagram")
public class InstagramAuthController {

    private final InstagramAuthService instagramAuthService;
    private final CurrentUserService currentUserService;

    public InstagramAuthController(InstagramAuthService instagramAuthService,
            CurrentUserService currentUserService) {
        this.instagramAuthService = instagramAuthService;
        this.currentUserService = currentUserService;
    }

    @GetMapping("/login")
    public ResponseEntity<Void> login() {

        User user = currentUserService.getCurrentUser();

        String authUrl =
                instagramAuthService.getAuthorizationUrl(user.getId());
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, authUrl)
                .build();
    }

    @GetMapping("/callback")
    public ResponseEntity<String> callback(@RequestParam String code, @RequestParam String state) {
        instagramAuthService.connectInstagram(code, state);
        return ResponseEntity.ok("Instagram Account Connected Successfully.");
    }

    @GetMapping("/refresh")
    public ResponseEntity<String> refreshToken(Authentication authentication) {

        User user = currentUserService.getCurrentUser();

        instagramAuthService.refreshToken(user.getId());

        return ResponseEntity.ok("Instagram token refreshed successfully");
    }
}