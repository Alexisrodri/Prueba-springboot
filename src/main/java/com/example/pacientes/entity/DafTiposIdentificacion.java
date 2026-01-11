package com.example.pacientes.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "DAF_TIPOS_IDENTIFICACION")
public class DafTiposIdentificacion {

    @Id
    @Column(name = "CODIGO_TIPO_IDENTIFICACION", length = 10)
    private String codigoTipoIdentificacion;

    @Column(name = "NOMBRE_TIPO_IDENTIFICACION", length = 100, nullable = false)
    private String nombreTipoIdentificacion;

    @Column(name = "ESTADO", length = 1)
    private String estado = "A";

    @OneToMany(mappedBy = "tipoIdentificacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MgmPacientes> pacientes;

    public DafTiposIdentificacion() {
    }

    public DafTiposIdentificacion(String codigoTipoIdentificacion, String nombreTipoIdentificacion, String estado) {
        this.codigoTipoIdentificacion = codigoTipoIdentificacion;
        this.nombreTipoIdentificacion = nombreTipoIdentificacion;
        this.estado = estado;
    }

    public String getCodigoTipoIdentificacion() {
        return codigoTipoIdentificacion;
    }

    public void setCodigoTipoIdentificacion(String codigoTipoIdentificacion) {
        this.codigoTipoIdentificacion = codigoTipoIdentificacion;
    }

    public String getNombreTipoIdentificacion() {
        return nombreTipoIdentificacion;
    }

    public void setNombreTipoIdentificacion(String nombreTipoIdentificacion) {
        this.nombreTipoIdentificacion = nombreTipoIdentificacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<MgmPacientes> getPacientes() {
        return pacientes;
    }

    public void setPacientes(List<MgmPacientes> pacientes) {
        this.pacientes = pacientes;
    }
}

