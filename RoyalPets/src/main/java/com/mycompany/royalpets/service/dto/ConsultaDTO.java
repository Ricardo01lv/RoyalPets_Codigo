package com.mycompany.royalpets.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.Consulta} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ConsultaDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 200)
    private String sintomas;

    @NotNull
    @Size(max = 250)
    private String diagnostico;

    @NotNull
    @Size(max = 100)
    private String notas;

    @NotNull
    private Instant fechaConsulta;

    @NotNull
    private CitaMedicaDTO citaMedica;

    @NotNull
    private HistorialClinicoDTO historialClinico;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Instant getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(Instant fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public CitaMedicaDTO getCitaMedica() {
        return citaMedica;
    }

    public void setCitaMedica(CitaMedicaDTO citaMedica) {
        this.citaMedica = citaMedica;
    }

    public HistorialClinicoDTO getHistorialClinico() {
        return historialClinico;
    }

    public void setHistorialClinico(HistorialClinicoDTO historialClinico) {
        this.historialClinico = historialClinico;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConsultaDTO)) {
            return false;
        }

        ConsultaDTO consultaDTO = (ConsultaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, consultaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ConsultaDTO{" +
            "id=" + getId() +
            ", sintomas='" + getSintomas() + "'" +
            ", diagnostico='" + getDiagnostico() + "'" +
            ", notas='" + getNotas() + "'" +
            ", fechaConsulta='" + getFechaConsulta() + "'" +
            ", citaMedica=" + getCitaMedica() +
            ", historialClinico=" + getHistorialClinico() +
            "}";
    }
}
