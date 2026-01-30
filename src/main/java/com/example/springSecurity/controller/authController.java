package com.example.springSecurity.controller;

import com.example.springSecurity.dto.LoginRequest;
import com.example.springSecurity.dto.LoginResponse;
import com.example.springSecurity.dto.SignupRequest;
import com.example.springSecurity.dto.SignupResponse;
import com.example.springSecurity.entity.User;
import com.example.springSecurity.exception.TooManyRequestsException;
import com.example.springSecurity.repository.AuthService;
import com.example.springSecurity.repository.UserService;
import com.example.springSecurity.service.LoginRateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class authController {

    private final AuthService authService;
    private final UserService userService;
    private final LoginRateLimiter loginRateLimiter;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest, HttpServletRequest request){

        String ip = request.getRemoteAddr();
        if(!loginRateLimiter.allowRequest(ip)){
            log.warn("Rate limit exceeded for IP: {}", ip);
            throw new TooManyRequestsException("Too many login attempts. Try again later.");
        }

            return ResponseEntity.ok(authService.login(loginRequest));

    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(@Valid @RequestBody SignupRequest signupRequest){
        User user = userService.register(signupRequest);

        SignupResponse response = new SignupResponse(
                user.getId(),
                user.getEmail(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
