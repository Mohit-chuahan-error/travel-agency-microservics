package com.travel.auth.DTO;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}