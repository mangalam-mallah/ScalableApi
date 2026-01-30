package com.example.springSecurity.service;

import com.example.springSecurity.dto.LoginRequest;
import com.example.springSecurity.dto.LoginResponse;
import com.example.springSecurity.repository.AuthService;
import com.example.springSecurity.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {

        log.info("Login attempt for email: {}", loginRequest.getEmail());
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        log.info("Login successfull for email: {}", loginRequest.getEmail());
        String token = jwtUtil.generateToken(loginRequest.getEmail());
        return new LoginResponse(token);
    }


}
