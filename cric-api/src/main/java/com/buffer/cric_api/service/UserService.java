package com.buffer.cric_api.service;

import com.buffer.cric_api.model.PlayerRequest;
import com.buffer.cric_api.model.PlayerResponse;
import com.buffer.cric_api.model.UserRequest;
import com.buffer.cric_api.model.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse addUser(UserRequest userRequest);

    String verifyUser(UserRequest request);
}
