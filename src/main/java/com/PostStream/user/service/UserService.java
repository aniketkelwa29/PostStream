package com.PostStream.user.service;
import com.PostStream.user.dto.UserRequest;
import com.PostStream.user.model.User;
import com.PostStream.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.ResponseCache;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(UserRequest userRequest){
        User user  = new User();
        user.setId(userRequest.getId());
        user.setUserName(userRequest.getUserName());
        user.setPassword(userRequest.getPassword());
        user.setEmailId(userRequest.getEmailId());
       return userRepository.save(user);
    }
    public User getUserByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }


    public User updateUser(UserRequest userRequest,String userName){

        User existingUser = getUserByUserName(userName);
        existingUser.setUserName(userRequest.getUserName());

        if(userRequest.getPassword()!=null) {

            existingUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }
        existingUser.setRoles(userRequest.getRole());
        return userRepository.save(existingUser);
    }


    public void deleteuserByUsername(String userName){
        userRepository.deleteByUsername(userName);
    }
}
