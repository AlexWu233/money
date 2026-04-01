package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;

public interface UserService {

    LoginResponse login(LoginRequest request);

    boolean validateToken(String token);

    String getUsernameFromToken(String token);
}
