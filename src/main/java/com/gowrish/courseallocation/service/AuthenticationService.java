package com.gowrish.courseallocation.service;

import com.gowrish.courseallocation.dto.*;
import com.gowrish.courseallocation.entity.User;
import com.gowrish.courseallocation.repository.UserRepository;
import com.gowrish.courseallocation.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;

    public AuthResponse register(
            RegisterRequest request) {

        User user = User.builder()
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        UserDetails userDetails =
                org.springframework.security
                        .core.userdetails.User
                        .builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .roles(user.getRole().name())
                        .build();

        String token =
                jwtUtil.generateToken(
                        userDetails);

        return new AuthResponse(token);
    }

    public AuthResponse login(
            LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        var user =
                userRepository.findByEmail(
                                request.getEmail())
                        .orElseThrow();

        UserDetails userDetails =
                org.springframework.security
                        .core.userdetails.User
                        .builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .roles(user.getRole().name())
                        .build();

        String token =
                jwtUtil.generateToken(
                        userDetails);

        return new AuthResponse(token);
    }
}