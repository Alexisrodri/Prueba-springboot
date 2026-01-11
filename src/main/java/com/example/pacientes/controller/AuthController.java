package com.example.pacientes.controller;

import com.example.pacientes.dto.ApiResponse;
import com.example.pacientes.dto.LoginRequest;
import com.example.pacientes.dto.LoginResponse;
import com.example.pacientes.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/autenticacion")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}

