package com.example.pacientes.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PacienteRequest {
    
    @NotNull(message = "Código de tipo de identificación es requerido")
    @NotBlank(message = "Código de tipo de identificación no puede estar vacío")
    private String codigoTipoIdentificacion;

    @NotNull(message = "Número de identificación es requerido")
    @NotBlank(message = "Número de identificación no puede estar vacío")
    private String numeroIdentificacion;

    @NotNull(message = "Primer nombre es requerido")
    @NotBlank(message = "Primer nombre no puede estar vacío")
    private String primerNombre;

    private String segundoNombre;

    @NotNull(message = "Primer apellido es requerido")
    @NotBlank(message = "Primer apellido no puede estar vacío")
    private String primerApellido;

    private String segundoApellido;

    @NotNull(message = "Email es requerido")
    @NotBlank(message = "Email no puede estar vacío")
    @Email(message = "Email debe ser válido")
    private String email;

    public PacienteRequest() {
    }

    public String getCodigoTipoIdentificacion() {
        return codigoTipoIdentificacion;
    }

    public void setCodigoTipoIdentificacion(String codigoTipoIdentificacion) {
        this.codigoTipoIdentificacion = codigoTipoIdentificacion;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

