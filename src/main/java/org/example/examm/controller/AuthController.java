package org.example.examm.controller;


import lombok.RequiredArgsConstructor;
import org.example.examm.dto.request.LoginRequest;
import org.example.examm.dto.request.SignUpRequest;
import org.example.examm.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService ;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void signUp(@RequestBody SignUpRequest signUpRequest) {

        authService.register(signUpRequest);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
