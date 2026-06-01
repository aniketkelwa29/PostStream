package com.PostStream.user.service;

import com.PostStream.user.dto.UserRequest;
import com.PostStream.user.model.User;
import com.PostStream.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRequest userRequest;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException{

        User user = userRepository.findByUserName(userName);

        if(user!=null){
            userRequest.setId(user.getId());
            userRequest.setUserName(user.getUserName());
            userRequest.setPassword(user.getPassword());
            userRequest.setEmailId(user.getEmailId());
            userRequest.setRole(user.getRoles());


            UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                    .username(user.getUserName())
                    .password(user.getPassword())
                    .roles(user.getRoles().name()).build();
            return userDetails;

        }

        throw new UsernameNotFoundException("UserName not found : "+userName);

    }
}
