package com.mycompany.royalpets.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.HistorialClinico} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HistorialClinicoDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant fechaCreacion;

    @Lob
    private String observaciones;

    @NotNull
    private MascotaDTO mascota;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public MascotaDTO getMascota() {
        return mascota;
    }

    public void setMascota(MascotaDTO mascota) {
        this.mascota = mascota;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HistorialClinicoDTO)) {
            return false;
        }

        HistorialClinicoDTO historialClinicoDTO = (HistorialClinicoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, historialClinicoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HistorialClinicoDTO{" +
            "id=" + getId() +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            ", mascota=" + getMascota() +
            "}";
    }
}
