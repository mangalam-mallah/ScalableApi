package com.example.springSecurity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class SignupResponse {

    private Long id;
    private String email;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant timestamp;

}
