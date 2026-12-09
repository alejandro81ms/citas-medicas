package com.alejandro.auth.services;

import com.alejandro.auth.dto.LoginRequest;
import com.alejandro.auth.dto.TokenResponse;

public interface AuthService {
    TokenResponse autenticar(LoginRequest request) throws Exception;
}