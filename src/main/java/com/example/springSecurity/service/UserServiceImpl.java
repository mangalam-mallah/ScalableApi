package com.example.springSecurity.service;

import com.example.springSecurity.dto.SignupRequest;
import com.example.springSecurity.entity.User;
import com.example.springSecurity.exception.UserAlreadyExistsException;
import com.example.springSecurity.repository.UserRepository;
import com.example.springSecurity.repository.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(SignupRequest request){
        if (repo.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

       return repo.save(user);
    }
}
