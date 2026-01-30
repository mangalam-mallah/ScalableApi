package com.example.springSecurity.repository;

import com.example.springSecurity.dto.SignupRequest;
import com.example.springSecurity.entity.User;

public interface UserService {
    User register(SignupRequest signupRequest);
}
