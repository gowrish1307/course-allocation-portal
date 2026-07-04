package com.gowrish.courseallocation.controller;

import com.gowrish.courseallocation.dto.*;
import com.gowrish.courseallocation.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService
            authenticationService;

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody
            RegisterRequest request) {

        return authenticationService
                .register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody
            LoginRequest request) {

        return authenticationService
                .login(request);
    }
}