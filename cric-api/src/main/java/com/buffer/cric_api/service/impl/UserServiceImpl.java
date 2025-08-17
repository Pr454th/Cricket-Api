package com.buffer.cric_api.service.impl;

import com.buffer.cric_api.entity.UserEntity;
import com.buffer.cric_api.model.UserRequest;
import com.buffer.cric_api.model.UserResponse;
import com.buffer.cric_api.repository.UserRepository;
import com.buffer.cric_api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Override
    public UserResponse addUser(UserRequest userRequest) {
        Long userId=Instant.now().getEpochSecond();
        UserEntity user= UserEntity.builder()
                .id(userId)
                .username(userRequest.getUsername())
                .password(bCryptPasswordEncoder.encode(userRequest.getPassword()))
                .build();
        System.out.println("RESPONSE"+repository.save(user));

        UserResponse response=UserResponse.builder()
                .id(userId)
                .status("SUCCESS")
                .message("user is created successfully!")
                .build();
        return response;
    }

    @Override
    public String verifyUser(UserRequest request) {
        Authentication authenticate=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
//        UserEntity user=repository.findByUsername(request.getUsername());
        if(authenticate.isAuthenticated()){
            return jwtService.generateToken(request);
        }
        return "Invalid credentials!";
    }
}
