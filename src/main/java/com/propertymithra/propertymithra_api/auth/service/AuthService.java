package com.propertymithra.propertymithra_api.auth.service;

import com.propertymithra.propertymithra_api.auth.dto.LoginRequest;
import com.propertymithra.propertymithra_api.auth.dto.LoginResponse;
import com.propertymithra.propertymithra_api.common.exception.BadRequestException;
import com.propertymithra.propertymithra_api.security.AuthUserPrincipal;
import com.propertymithra.propertymithra_api.security.CustomUserDetailsService;
import com.propertymithra.propertymithra_api.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final CustomUserDetailsService customUserDetailsService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(CustomUserDetailsService customUserDetailsService,
                       JwtService jwtService,
                       PasswordEncoder passwordEncoder) {
        this.customUserDetailsService = customUserDetailsService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {
        AuthUserPrincipal principal = customUserDetailsService.loadPrincipalByUsername(request.getUsername());

        if (principal.getPassword() == null || !passwordEncoder.matches(request.getPassword(), principal.getPassword())) {
            throw new BadRequestException("Invalid username or password");
        }

        String token = jwtService.generateToken(principal);

        LoginResponse response = new LoginResponse();
        response.setAccessToken(token);
        response.setTokenType("Bearer");
        response.setUserId(principal.getUserId());
        response.setRole(principal.getRoleEnum().name());
        response.setDisplayName(principal.getDisplayName());

        return response;
    }
}
