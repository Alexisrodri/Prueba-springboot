package com.example.pacientes.service;

import com.example.pacientes.dto.ApiResponse;
import com.example.pacientes.dto.PacienteRequest;
import com.example.pacientes.entity.DafTiposIdentificacion;
import com.example.pacientes.entity.MgmPacientes;
import com.example.pacientes.repository.DafTiposIdentificacionRepository;
import com.example.pacientes.repository.MgmPacientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private MgmPacientesRepository pacienteRepository;

    @Autowired
    private DafTiposIdentificacionRepository tipoIdentificacionRepository;

    @Transactional
    public ResponseEntity<ApiResponse<MgmPacientes>> createPaciente(PacienteRequest request, String usuario) {
        Optional<DafTiposIdentificacion> tipoOpt = tipoIdentificacionRepository
                .findByCodigoTipoIdentificacionAndEstado(request.getCodigoTipoIdentificacion(), "A");

        if (tipoOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("El tipo de identificación no existe o está inactivo"));
        }

        Optional<MgmPacientes> existente = pacienteRepository
                .findByNumeroIdentificacion(request.getNumeroIdentificacion());

        if (existente.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Ya existe un paciente con este número de identificación"));
        }

        MgmPacientes paciente = new MgmPacientes();
        paciente.setCodigoTipoIdentificacion(request.getCodigoTipoIdentificacion());
        paciente.setNumeroIdentificacion(request.getNumeroIdentificacion());
        paciente.setPrimerNombre(request.getPrimerNombre());
        paciente.setSegundoNombre(request.getSegundoNombre());
        paciente.setPrimerApellido(request.getPrimerApellido());
        paciente.setSegundoApellido(request.getSegundoApellido());
        paciente.setEmail(request.getEmail());
        paciente.setEstado("A");
        paciente.setFechaIngreso(new Date());
        paciente.setUsuarioIngreso(usuario);

        paciente.generarNombreCompleto();

        MgmPacientes saved = pacienteRepository.save(paciente);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(saved, "Paciente creado exitosamente"));
    }

    @Transactional
    public ResponseEntity<ApiResponse<MgmPacientes>> updatePaciente(Long idPaciente, PacienteRequest request, String usuario) {
        Optional<MgmPacientes> pacienteOpt = pacienteRepository.findById(idPaciente);

        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Paciente no encontrado"));
        }

        MgmPacientes paciente = pacienteOpt.get();

        if (request.getCodigoTipoIdentificacion() != null && 
            !request.getCodigoTipoIdentificacion().equals(paciente.getCodigoTipoIdentificacion())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("No se puede modificar el código de tipo de identificación"));
        }

        if (request.getNumeroIdentificacion() != null && 
            !request.getNumeroIdentificacion().equals(paciente.getNumeroIdentificacion())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("No se puede modificar el número de identificación"));
        }

        if (request.getPrimerNombre() != null) {
            paciente.setPrimerNombre(request.getPrimerNombre());
        }
        if (request.getSegundoNombre() != null) {
            paciente.setSegundoNombre(request.getSegundoNombre());
        }
        if (request.getPrimerApellido() != null) {
            paciente.setPrimerApellido(request.getPrimerApellido());
        }
        if (request.getSegundoApellido() != null) {
            paciente.setSegundoApellido(request.getSegundoApellido());
        }
        if (request.getEmail() != null) {
            paciente.setEmail(request.getEmail());
        }

        paciente.setFechaModificacion(new Date());
        paciente.setUsuarioModificacion(usuario);

        paciente.generarNombreCompleto();

        MgmPacientes updated = pacienteRepository.save(paciente);
        return ResponseEntity.ok(ApiResponse.success(updated, "Paciente actualizado exitosamente"));
    }

    @Transactional
    public ResponseEntity<ApiResponse<Void>> deletePaciente(Long idPaciente, String usuario) {
        Optional<MgmPacientes> pacienteOpt = pacienteRepository.findById(idPaciente);

        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Paciente no encontrado"));
        }

        MgmPacientes paciente = pacienteOpt.get();
        paciente.setEstado("I");
        paciente.setFechaModificacion(new Date());
        paciente.setUsuarioModificacion(usuario);

        pacienteRepository.save(paciente);
        return ResponseEntity.ok(ApiResponse.success(null, "Paciente inactivado exitosamente"));
    }

    public ResponseEntity<ApiResponse<MgmPacientes>> getPacienteById(Long idPaciente) {
        Optional<MgmPacientes> pacienteOpt = pacienteRepository.findById(idPaciente);

        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Paciente no encontrado"));
        }

        return ResponseEntity.ok(ApiResponse.success(pacienteOpt.get(), "Paciente encontrado"));
    }

    public ResponseEntity<ApiResponse<List<MgmPacientes>>> getPacientes(
            String numeroIdentificacion,
            String nombreCompleto,
            String email,
            String estado,
            int page,
            int pageSize) {

        String estadoFiltro = (estado != null && !estado.isEmpty()) ? estado : "A";

        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<MgmPacientes> pacientesPage = pacienteRepository.findByFilters(
                numeroIdentificacion,
                nombreCompleto,
                email,
                estadoFiltro,
                pageable
        );

        ApiResponse<List<MgmPacientes>> response = ApiResponse.success(
                pacientesPage.getContent(),
                "Pacientes encontrados"
        );

        ApiResponse.Pagination pagination = new ApiResponse.Pagination(
                page,
                pageSize,
                pacientesPage.getTotalElements(),
                pacientesPage.getTotalPages()
        );
        response.setPagination(pagination);

        return ResponseEntity.ok(response);
    }
}

