package com.example.pacientes.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "MGM_PACIENTES")
@SequenceGenerator(name = "paciente_seq", sequenceName = "MGM_SEQ_PACIENT", allocationSize = 1)
public class MgmPacientes {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "paciente_seq")
    @Column(name = "ID_PACIENTE")
    private Long idPaciente;

    @Column(name = "CODIGO_TIPO_IDENTIFICACION", length = 10, nullable = false, updatable = false)
    private String codigoTipoIdentificacion;

    @Column(name = "NUMERO_IDENTIFICACION", length = 20, nullable = false, unique = true, updatable = false)
    private String numeroIdentificacion;

    @Column(name = "PRIMER_NOMBRE", length = 100, nullable = false)
    private String primerNombre;

    @Column(name = "SEGUNDO_NOMBRE", length = 100)
    private String segundoNombre;

    @Column(name = "PRIMER_APELLIDO", length = 100, nullable = false)
    private String primerApellido;

    @Column(name = "SEGUNDO_APELLIDO", length = 100)
    private String segundoApellido;

    @Column(name = "NOMBRE_COMPLETO", length = 400, nullable = false)
    private String nombreCompleto;

    @Column(name = "EMAIL", length = 200, nullable = false)
    private String email;

    @Column(name = "ESTADO", length = 1)
    private String estado = "A";

    @Column(name = "FECHA_INGRESO")
    @Temporal(TemporalType.DATE)
    private Date fechaIngreso;

    @Column(name = "USUARIO_INGRESO", length = 50)
    private String usuarioIngreso;

    @Column(name = "FECHA_MODIFICACION")
    @Temporal(TemporalType.DATE)
    private Date fechaModificacion;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CODIGO_TIPO_IDENTIFICACION", referencedColumnName = "CODIGO_TIPO_IDENTIFICACION", insertable = false, updatable = false)
    private DafTiposIdentificacion tipoIdentificacion;

    @PrePersist
    @PreUpdate
    public void generarNombreCompleto() {
        StringBuilder nombre = new StringBuilder();
        nombre.append(primerNombre != null ? primerNombre : "");
        if (segundoNombre != null && !segundoNombre.isEmpty()) {
            nombre.append(" ").append(segundoNombre);
        }
        nombre.append(" ").append(primerApellido != null ? primerApellido : "");
        if (segundoApellido != null && !segundoApellido.isEmpty()) {
            nombre.append(" ").append(segundoApellido);
        }
        this.nombreCompleto = nombre.toString().trim();
    }

    public MgmPacientes() {
    }

    public Long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Long idPaciente) {
        this.idPaciente = idPaciente;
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

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public DafTiposIdentificacion getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(DafTiposIdentificacion tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }
}

