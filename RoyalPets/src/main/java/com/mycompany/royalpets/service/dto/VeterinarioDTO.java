package com.mycompany.royalpets.service.dto;

import com.mycompany.royalpets.domain.enumeration.Estado;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.Veterinario} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VeterinarioDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String licenciaProfesional;

    @NotNull
    @Size(max = 50)
    private String especialidad;

    @NotNull
    private Estado estado;

    @NotNull
    private LocalTime horaInicioJornada;

    @NotNull
    private LocalTime horaFinJornada;

    @NotNull
    @Size(max = 50)
    private String diasAtencion;

    @NotNull
    private Integer duracionCita;

    @NotNull
    private PerfilDTO perfil;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLicenciaProfesional() {
        return licenciaProfesional;
    }

    public void setLicenciaProfesional(String licenciaProfesional) {
        this.licenciaProfesional = licenciaProfesional;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public LocalTime getHoraInicioJornada() {
        return horaInicioJornada;
    }

    public void setHoraInicioJornada(LocalTime horaInicioJornada) {
        this.horaInicioJornada = horaInicioJornada;
    }

    public LocalTime getHoraFinJornada() {
        return horaFinJornada;
    }

    public void setHoraFinJornada(LocalTime horaFinJornada) {
        this.horaFinJornada = horaFinJornada;
    }

    public String getDiasAtencion() {
        return diasAtencion;
    }

    public void setDiasAtencion(String diasAtencion) {
        this.diasAtencion = diasAtencion;
    }

    public Integer getDuracionCita() {
        return duracionCita;
    }

    public void setDuracionCita(Integer duracionCita) {
        this.duracionCita = duracionCita;
    }

    public PerfilDTO getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilDTO perfil) {
        this.perfil = perfil;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VeterinarioDTO)) {
            return false;
        }

        VeterinarioDTO veterinarioDTO = (VeterinarioDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, veterinarioDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VeterinarioDTO{" +
            "id=" + getId() +
            ", licenciaProfesional='" + getLicenciaProfesional() + "'" +
            ", especialidad='" + getEspecialidad() + "'" +
            ", estado='" + getEstado() + "'" +
            ", horaInicioJornada='" + getHoraInicioJornada() + "'" +
            ", horaFinJornada='" + getHoraFinJornada() + "'" +
            ", diasAtencion='" + getDiasAtencion() + "'" +
            ", duracionCita=" + getDuracionCita() +
            ", perfil=" + getPerfil() +
            "}";
    }
}
