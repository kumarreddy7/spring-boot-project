package com.infinitevoidinteractive.authapp.auth.service;

import com.infinitevoidinteractive.authapp.auth.dto.AuthResponse;
import com.infinitevoidinteractive.authapp.auth.dto.RegisterRequest;
import com.infinitevoidinteractive.authapp.auth.dto.LoginRequest;

public interface UserService {

    AuthResponse loginUser(LoginRequest request);
    AuthResponse registerUser(RegisterRequest request);
}

