package com.PostStream.auth.service;

import com.PostStream.auth.dto.UserRequest;
import com.PostStream.auth.model.User;
import com.PostStream.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder  passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    public User createUser(UserRequest userRequest) {
        User user = new User();
        user.setId(userRequest.getId());
        user.setUserName(userRequest.getUserName());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmailId(userRequest.getEmailId());
        user.setRoles(userRequest.getRole());

        if(userRepository.existsByUserName(userRequest.getUserName())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"userNameAlready exists");
        }
        if(userRepository.existsByEmailId(userRequest.getEmailId()))
        {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"emailAlready exists");
        }
            return userRepository.save(user);
    }

    public User getUserCreds(String userName) {

        return userRepository.findByUserName(userName);
    }

    public User updateUser(UserRequest userRequest, String userName ) {

        User existingUser = getUserCreds(userName);

        if(userRequest.getEmailId()!=null){
            existingUser.setEmailId(userRequest.getEmailId());
        }
        if (userRequest.getPassword() != null) {

            existingUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }
        existingUser.setRoles(userRequest.getRole());
        return userRepository.save(existingUser);
    }

    public void deleteuserByUsername(String userName) {
        userRepository.deleteByUserName(userName);
    }
}
