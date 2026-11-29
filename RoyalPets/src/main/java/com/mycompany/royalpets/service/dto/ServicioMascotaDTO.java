package com.mycompany.royalpets.service.dto;

import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.ServicioMascota} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ServicioMascotaDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant fechaServicio;

    @NotNull
    private EstadoAgenda estado;

    @NotNull
    private ServicioDTO servicio;

    @NotNull
    private CitaServicioDTO citaServicio;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaServicio() {
        return fechaServicio;
    }

    public void setFechaServicio(Instant fechaServicio) {
        this.fechaServicio = fechaServicio;
    }

    public EstadoAgenda getEstado() {
        return estado;
    }

    public void setEstado(EstadoAgenda estado) {
        this.estado = estado;
    }

    public ServicioDTO getServicio() {
        return servicio;
    }

    public void setServicio(ServicioDTO servicio) {
        this.servicio = servicio;
    }

    public CitaServicioDTO getCitaServicio() {
        return citaServicio;
    }

    public void setCitaServicio(CitaServicioDTO citaServicio) {
        this.citaServicio = citaServicio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ServicioMascotaDTO)) {
            return false;
        }

        ServicioMascotaDTO servicioMascotaDTO = (ServicioMascotaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, servicioMascotaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ServicioMascotaDTO{" +
            "id=" + getId() +
            ", fechaServicio='" + getFechaServicio() + "'" +
            ", estado='" + getEstado() + "'" +
            ", servicio=" + getServicio() +
            ", citaServicio=" + getCitaServicio() +
            "}";
    }
}
