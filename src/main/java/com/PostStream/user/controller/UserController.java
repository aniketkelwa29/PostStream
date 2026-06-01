package com.PostStream.user.controller;

import com.PostStream.user.dto.UserRequest;
import com.PostStream.user.model.User;
import com.PostStream.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/getuserx")
    public ResponseEntity<User>getUserByUserName(@PathVariable String userName){

        User getUser = userService.getUserByUserName(userName);
        return new ResponseEntity<>(getUser,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<User>createUser(@RequestBody UserRequest userRequest)
    {
        User saveUser = userService.createUser(userRequest);

        return new ResponseEntity<>(saveUser,HttpStatus.CREATED);
    }

    @PutMapping()
    public ResponseEntity<User>updateUser(@RequestBody UserRequest userRequest){

        String userName = userRequest.getUserName();
      User updatedUser =  userService.updateUser(userRequest,userName);

      return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    }

    @DeleteMapping()
    public ResponseEntity<User>deleteUser(@RequestBody String userName){

      userService.deleteuserByUsername(userName);
        return new ResponseEntity<>(HttpStatus.OK);
    }




}
