package com.propertymithra.propertymithra_api.auth.controller;

import com.propertymithra.propertymithra_api.auth.dto.LoginRequest;
import com.propertymithra.propertymithra_api.auth.dto.LoginResponse;
import com.propertymithra.propertymithra_api.auth.service.AuthService;
import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping("/api/auth")
@RestController
@Tag(name = "Authentication", description = "Authentication APIs")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    @Tag(name = "Authentication", description = "Authentication APIs")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(authService.login(request));
    }
}
