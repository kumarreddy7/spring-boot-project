package com.infinitevoidinteractive.authapp.auth.service.impl;

import com.infinitevoidinteractive.authapp.auth.dto.AuthResponse;
import com.infinitevoidinteractive.authapp.auth.dto.RegisterRequest;
import com.infinitevoidinteractive.authapp.auth.dto.LoginRequest;
import com.infinitevoidinteractive.authapp.auth.entity.User;
import com.infinitevoidinteractive.authapp.auth.repository.UserRepository;
import com.infinitevoidinteractive.authapp.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public AuthResponse loginUser(LoginRequest request) {
        Optional<User> optionalUser =
                userRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");

        }

        User user = optionalUser.get();
        boolean isPasswordCorrect =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );
        // request.getPassword().equals(user.getPassword())


        if (!isPasswordCorrect) {
            throw new RuntimeException("Invalid Password");

        }

        return AuthResponse.builder()
                .message("Login Successful")
                .token(null)
                .build();
    }
        public AuthResponse registerUser (RegisterRequest request){

            if (userRepository.findByEmail(request.getEmail()).isPresent()) {
                throw new RuntimeException("Email already exists");
            }

            User user = User.builder()
                    .name(request.getName())
                    .age(request.getAge())
                    .gender(request.getGender())
                    .email(request.getEmail())
                    .phoneNumber(request.getPhoneNumber())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .build();


            userRepository.save(user);

            return AuthResponse.builder()
                    .message("User Registered Successfully")
                    .build();


        }
    }
