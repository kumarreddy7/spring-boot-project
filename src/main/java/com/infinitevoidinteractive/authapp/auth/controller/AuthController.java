package com.infinitevoidinteractive.authapp.auth.controller;

import com.infinitevoidinteractive.authapp.auth.dto.AuthResponse;
import com.infinitevoidinteractive.authapp.auth.dto.RegisterRequest;
import com.infinitevoidinteractive.authapp.auth.dto.LoginRequest;
import com.infinitevoidinteractive.authapp.auth.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public AuthResponse registerUser(@RequestBody RegisterRequest request){

        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse loginUser(@RequestBody LoginRequest request){
        return userService.loginUser(request);
    }

}