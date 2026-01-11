package com.example.pacientes.repository;

import com.example.pacientes.entity.DafTiposIdentificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DafTiposIdentificacionRepository extends JpaRepository<DafTiposIdentificacion, String> {
    Optional<DafTiposIdentificacion> findByCodigoTipoIdentificacionAndEstado(String codigo, String estado);
}

