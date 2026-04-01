package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class LoginResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private String token;
    private String username;
    private String realName;
    private LocalDateTime loginTime;
    private Long expiresIn;
}
