package org.example.examm.service;


import org.example.examm.dto.request.LoginRequest;
import org.example.examm.dto.request.SignUpRequest;

public interface AuthService {

    void register (SignUpRequest signUpRequest);

    String login(LoginRequest request);
}
