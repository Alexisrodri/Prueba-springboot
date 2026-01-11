package com.example.pacientes.service;

import com.example.pacientes.dto.ApiResponse;
import com.example.pacientes.dto.LoginRequest;
import com.example.pacientes.dto.LoginResponse;
import com.example.pacientes.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final String VALID_USERNAME = "VERIS";
    private static final String VALID_PASSWORD = "PRUEBAS123";

    @Autowired
    private JwtUtil jwtUtil;

    public ResponseEntity<ApiResponse<LoginResponse>> login(LoginRequest request) {
        if (request.getUsuario() == null || request.getClave() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Usuario y clave son requeridos"));
        }

        if (!VALID_USERNAME.equals(request.getUsuario()) || !VALID_PASSWORD.equals(request.getClave())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error("Credenciales inválidas"));
        }

        String token = jwtUtil.generateToken(request.getUsuario());
        LoginResponse response = new LoginResponse(token, "Bearer");

        return ResponseEntity.ok(ApiResponse.success(response, "Autenticación exitosa"));
    }
}

