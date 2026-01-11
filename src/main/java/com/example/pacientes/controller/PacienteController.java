package com.example.pacientes.controller;

import com.example.pacientes.dto.ApiResponse;
import com.example.pacientes.dto.PacienteRequest;
import com.example.pacientes.entity.MgmPacientes;
import com.example.pacientes.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @PostMapping
    public ResponseEntity<ApiResponse<MgmPacientes>> createPaciente(
            @Valid @RequestBody PacienteRequest request,
            Authentication authentication) {
        String usuario = authentication != null ? authentication.getName() : "SYSTEM";
        return pacienteService.createPaciente(request, usuario);
    }

    @PutMapping("/{idPaciente}")
    public ResponseEntity<ApiResponse<MgmPacientes>> updatePaciente(
            @PathVariable Long idPaciente,
            @Valid @RequestBody PacienteRequest request,
            Authentication authentication) {
        String usuario = authentication != null ? authentication.getName() : "SYSTEM";
        return pacienteService.updatePaciente(idPaciente, request, usuario);
    }

    @DeleteMapping("/{idPaciente}")
    public ResponseEntity<ApiResponse<Void>> deletePaciente(
            @PathVariable Long idPaciente,
            Authentication authentication) {
        String usuario = authentication != null ? authentication.getName() : "SYSTEM";
        return pacienteService.deletePaciente(idPaciente, usuario);
    }

    @GetMapping("/{idPaciente}")
    public ResponseEntity<ApiResponse<MgmPacientes>> getPacienteById(@PathVariable Long idPaciente) {
        return pacienteService.getPacienteById(idPaciente);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MgmPacientes>>> getPacientes(
            @RequestParam(required = false) String numeroIdentificacion,
            @RequestParam(required = false) String nombreCompleto,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String estado,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        return pacienteService.getPacientes(numeroIdentificacion, nombreCompleto, email, estado, page, pageSize);
    }
}

