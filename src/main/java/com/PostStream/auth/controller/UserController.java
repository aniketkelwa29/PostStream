package com.PostStream.auth.controller;

import com.PostStream.auth.dto.UserRequest;
import com.PostStream.auth.model.Role;
import com.PostStream.auth.model.User;
import com.PostStream.auth.repository.UserRepository;
import com.PostStream.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.crypto.spec.PSource;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<User> getUserCreds(Authentication authentication) {
        String userName = authentication.getName();
        User getUser = userService.getUserCreds(userName);
        return new ResponseEntity<>(getUser, HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<User> createUser(@RequestBody UserRequest userRequest) {

        String userName = userRequest.getUserName();
        String emailId = userRequest.getEmailId();
        if (userRequest.getRole() == null) {
            userRequest.setRole(Role.USER);
        }

        if (userRepository.existsByUserName(userName)) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        if (userRepository.existsByEmailId(emailId)) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        userService.createUser(userRequest);


        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody UserRequest userRequest, Authentication authentication) {
        String userName = authentication.getName();
        User updatedUser = userService.updateUser(userRequest, userName);

        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<User> deleteUser(@RequestBody String userName) {

        userService.deleteuserByUsername(userName);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
