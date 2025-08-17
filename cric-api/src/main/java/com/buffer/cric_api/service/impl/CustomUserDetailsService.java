package com.buffer.cric_api.service.impl;

import com.buffer.cric_api.entity.UserEntity;
import com.buffer.cric_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user=repository.findByUsername(username);
        if(user!=null){
            System.out.println(user);
            return new CustomUserDetails(user);
        }
        else{
            throw new UsernameNotFoundException("USER NOT FOUND");
        }
    }
}
