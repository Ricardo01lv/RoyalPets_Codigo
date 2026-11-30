package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * A ServicioMascota.
 */
@Entity
@Table(name = "servicio_mascota")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ServicioMascota implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_servicio_mascota")
    @SequenceGenerator(name = "sequence_servicio_mascota", sequenceName = "sequence_servicio_mascota_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_servicio", nullable = false)
    private Instant fechaServicio;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoAgenda estado;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "servicioMascotas" }, allowSetters = true)
    private Servicio servicio;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "servicioMascotas", "mascota", "empleado" }, allowSetters = true)
    private CitaServicio citaServicio;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ServicioMascota id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaServicio() {
        return this.fechaServicio;
    }

    public ServicioMascota fechaServicio(Instant fechaServicio) {
        this.setFechaServicio(fechaServicio);
        return this;
    }

    public void setFechaServicio(Instant fechaServicio) {
        this.fechaServicio = fechaServicio;
    }

    public EstadoAgenda getEstado() {
        return this.estado;
    }

    public ServicioMascota estado(EstadoAgenda estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoAgenda estado) {
        this.estado = estado;
    }

    public Servicio getServicio() {
        return this.servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public ServicioMascota servicio(Servicio servicio) {
        this.setServicio(servicio);
        return this;
    }

    public CitaServicio getCitaServicio() {
        return this.citaServicio;
    }

    public void setCitaServicio(CitaServicio citaServicio) {
        this.citaServicio = citaServicio;
    }

    public ServicioMascota citaServicio(CitaServicio citaServicio) {
        this.setCitaServicio(citaServicio);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ServicioMascota)) {
            return false;
        }
        return getId() != null && getId().equals(((ServicioMascota) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ServicioMascota{" +
            "id=" + getId() +
            ", fechaServicio='" + getFechaServicio() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
