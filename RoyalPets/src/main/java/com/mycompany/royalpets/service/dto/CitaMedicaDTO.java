package com.mycompany.royalpets.service.dto;

import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.CitaMedica} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaMedicaDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate fechaCita;

    @NotNull
    @Size(max = 150)
    private String motivoCita;

    @NotNull
    private LocalTime horaInicio;

    @NotNull
    private LocalTime horaFin;

    @NotNull
    private EstadoAgenda estado;

    @NotNull
    private MascotaDTO mascota;

    @NotNull
    private VeterinarioDTO veterinario;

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

    public String getMotivoCita() {
        return motivoCita;
    }

    public void setMotivoCita(String motivoCita) {
        this.motivoCita = motivoCita;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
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

    public VeterinarioDTO getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(VeterinarioDTO veterinario) {
        this.veterinario = veterinario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CitaMedicaDTO)) {
            return false;
        }

        CitaMedicaDTO citaMedicaDTO = (CitaMedicaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, citaMedicaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaMedicaDTO{" +
            "id=" + getId() +
            ", fechaCita='" + getFechaCita() + "'" +
            ", motivoCita='" + getMotivoCita() + "'" +
            ", horaInicio='" + getHoraInicio() + "'" +
            ", horaFin='" + getHoraFin() + "'" +
            ", estado='" + getEstado() + "'" +
            ", mascota=" + getMascota() +
            ", veterinario=" + getVeterinario() +
            "}";
    }
}
