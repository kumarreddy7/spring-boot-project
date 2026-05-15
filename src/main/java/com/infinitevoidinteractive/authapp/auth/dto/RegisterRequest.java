package com.infinitevoidinteractive.authapp.auth.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    private String name;

    private Integer age;

    private String gender;

    private String email;

    private String phoneNumber;

    private String password;

    private String confirmPassword;
}