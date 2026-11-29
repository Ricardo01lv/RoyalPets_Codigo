package com.mycompany.royalpets.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.Tratamiento} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TratamientoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 150)
    private String medicina;

    @NotNull
    @Size(max = 200)
    private String indicaciones;

    @NotNull
    @Size(max = 100)
    private String duracion;

    @Lob
    private String observaciones;

    @NotNull
    private ConsultaDTO consulta;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicina() {
        return medicina;
    }

    public void setMedicina(String medicina) {
        this.medicina = medicina;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public ConsultaDTO getConsulta() {
        return consulta;
    }

    public void setConsulta(ConsultaDTO consulta) {
        this.consulta = consulta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TratamientoDTO)) {
            return false;
        }

        TratamientoDTO tratamientoDTO = (TratamientoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tratamientoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TratamientoDTO{" +
            "id=" + getId() +
            ", medicina='" + getMedicina() + "'" +
            ", indicaciones='" + getIndicaciones() + "'" +
            ", duracion='" + getDuracion() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            ", consulta=" + getConsulta() +
            "}";
    }
}
