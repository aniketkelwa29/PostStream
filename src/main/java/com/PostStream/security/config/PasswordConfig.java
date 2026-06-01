package com.PostStream.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordConfig {
    @Bean
   private BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
