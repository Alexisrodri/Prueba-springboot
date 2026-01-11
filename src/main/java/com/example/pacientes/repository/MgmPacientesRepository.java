package com.example.pacientes.repository;

import com.example.pacientes.entity.MgmPacientes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MgmPacientesRepository extends JpaRepository<MgmPacientes, Long> {
    
    Optional<MgmPacientes> findByNumeroIdentificacion(String numeroIdentificacion);

    @Query("SELECT p FROM MgmPacientes p WHERE " +
           "(:numeroIdentificacion IS NULL OR p.numeroIdentificacion = :numeroIdentificacion) AND " +
           "(:nombreCompleto IS NULL OR UPPER(p.nombreCompleto) LIKE UPPER(CONCAT('%', :nombreCompleto, '%'))) AND " +
           "(:email IS NULL OR UPPER(p.email) LIKE UPPER(CONCAT('%', :email, '%'))) AND " +
           "(:estado IS NULL OR p.estado = :estado)")
    Page<MgmPacientes> findByFilters(
            @Param("numeroIdentificacion") String numeroIdentificacion,
            @Param("nombreCompleto") String nombreCompleto,
            @Param("email") String email,
            @Param("estado") String estado,
            Pageable pageable
    );
}

