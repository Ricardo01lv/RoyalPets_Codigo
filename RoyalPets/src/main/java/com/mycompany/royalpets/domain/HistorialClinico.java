package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * A HistorialClinico.
 */
@Entity
@Table(name = "historial_clinico")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HistorialClinico implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_historial_clinico")
    @SequenceGenerator(name = "sequence_historial_clinico", sequenceName = "sequence_historial_clinico_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_creacion", nullable = false)
    private Instant fechaCreacion;

    @Lob
    @Column(name = "observaciones")
    private String observaciones;

    @JsonIgnoreProperties(value = { "citaMedicas", "citaServicios", "cliente", "historialClinico" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Mascota mascota;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "historialClinico")
    @JsonIgnoreProperties(value = { "citaMedica", "tratamientos", "historialClinico" }, allowSetters = true)
    private Set<Consulta> consultas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public HistorialClinico id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public HistorialClinico fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public HistorialClinico observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Mascota getMascota() {
        return this.mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public HistorialClinico mascota(Mascota mascota) {
        this.setMascota(mascota);
        return this;
    }

    public Set<Consulta> getConsultas() {
        return this.consultas;
    }

    public void setConsultas(Set<Consulta> consultas) {
        if (this.consultas != null) {
            this.consultas.forEach(i -> i.setHistorialClinico(null));
        }
        if (consultas != null) {
            consultas.forEach(i -> i.setHistorialClinico(this));
        }
        this.consultas = consultas;
    }

    public HistorialClinico consultas(Set<Consulta> consultas) {
        this.setConsultas(consultas);
        return this;
    }

    public HistorialClinico addConsulta(Consulta consulta) {
        this.consultas.add(consulta);
        consulta.setHistorialClinico(this);
        return this;
    }

    public HistorialClinico removeConsulta(Consulta consulta) {
        this.consultas.remove(consulta);
        consulta.setHistorialClinico(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HistorialClinico)) {
            return false;
        }
        return getId() != null && getId().equals(((HistorialClinico) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HistorialClinico{" +
            "id=" + getId() +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            "}";
    }
}
