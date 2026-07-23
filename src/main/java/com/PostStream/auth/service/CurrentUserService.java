package com.PostStream.auth.service;

import com.PostStream.auth.model.User;
import com.PostStream.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
public class CurrentUserService
{
    @Autowired
    private UserRepository userRepository;
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String userName = authentication.getName();

        User user  = userRepository.findByUserName(userName);

        if(user == null){
           throw new  RuntimeException("User Not Found") ;
        }

        return user;
    }
}
