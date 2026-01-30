package com.example.springSecurity.repository;

import com.example.springSecurity.dto.LoginRequest;
import com.example.springSecurity.dto.LoginResponse;


public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);
}
