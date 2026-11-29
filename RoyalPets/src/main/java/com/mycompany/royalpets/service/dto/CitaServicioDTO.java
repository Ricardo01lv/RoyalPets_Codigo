package com.mycompany.royalpets.service.dto;

import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.CitaServicio} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaServicioDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate fechaCita;

    @NotNull
    private LocalTime horaCita;

    @NotNull
    private EstadoAgenda estado;

    @NotNull
    private MascotaDTO mascota;

    @NotNull
    private EmpleadoDTO empleado;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
    }

    public LocalTime getHoraCita() {
        return horaCita;
    }

    public void setHoraCita(LocalTime horaCita) {
        this.horaCita = horaCita;
    }

    public EstadoAgenda getEstado() {
        return estado;
    }

    public void setEstado(EstadoAgenda estado) {
        this.estado = estado;
    }

    public MascotaDTO getMascota() {
        return mascota;
    }

    public void setMascota(MascotaDTO mascota) {
        this.mascota = mascota;
    }

    public EmpleadoDTO getEmpleado() {
        return empleado;
    }

    public void setEmpleado(EmpleadoDTO empleado) {
        this.empleado = empleado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CitaServicioDTO)) {
            return false;
        }

        CitaServicioDTO citaServicioDTO = (CitaServicioDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, citaServicioDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaServicioDTO{" +
            "id=" + getId() +
            ", fechaCita='" + getFechaCita() + "'" +
            ", horaCita='" + getHoraCita() + "'" +
            ", estado='" + getEstado() + "'" +
            ", mascota=" + getMascota() +
            ", empleado=" + getEmpleado() +
            "}";
    }
}
