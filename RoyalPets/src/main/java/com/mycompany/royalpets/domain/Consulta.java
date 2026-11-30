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
 * A Consulta.
 */
@Entity
@Table(name = "consulta")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Consulta implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequence_consulta", sequenceName = "sequence_consulta_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 200)
    @Column(name = "sintomas", length = 200, nullable = false)
    private String sintomas;

    @NotNull
    @Size(max = 250)
    @Column(name = "diagnostico", length = 250, nullable = false)
    private String diagnostico;

    @NotNull
    @Size(max = 100)
    @Column(name = "notas", length = 100, nullable = false)
    private String notas;

    @NotNull
    @Column(name = "fecha_consulta", nullable = false)
    private Instant fechaConsulta;

    @JsonIgnoreProperties(value = { "mascota", "veterinario", "consulta" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private CitaMedica citaMedica;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "consulta")
    @JsonIgnoreProperties(value = { "consulta" }, allowSetters = true)
    private Set<Tratamiento> tratamientos = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "mascota", "consultas" }, allowSetters = true)
    private HistorialClinico historialClinico;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Consulta id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSintomas() {
        return this.sintomas;
    }

    public Consulta sintomas(String sintomas) {
        this.setSintomas(sintomas);
        return this;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getDiagnostico() {
        return this.diagnostico;
    }

    public Consulta diagnostico(String diagnostico) {
        this.setDiagnostico(diagnostico);
        return this;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getNotas() {
        return this.notas;
    }

    public Consulta notas(String notas) {
        this.setNotas(notas);
        return this;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Instant getFechaConsulta() {
        return this.fechaConsulta;
    }

    public Consulta fechaConsulta(Instant fechaConsulta) {
        this.setFechaConsulta(fechaConsulta);
        return this;
    }

    public void setFechaConsulta(Instant fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public CitaMedica getCitaMedica() {
        return this.citaMedica;
    }

    public void setCitaMedica(CitaMedica citaMedica) {
        this.citaMedica = citaMedica;
    }

    public Consulta citaMedica(CitaMedica citaMedica) {
        this.setCitaMedica(citaMedica);
        return this;
    }

    public Set<Tratamiento> getTratamientos() {
        return this.tratamientos;
    }

    public void setTratamientos(Set<Tratamiento> tratamientos) {
        if (this.tratamientos != null) {
            this.tratamientos.forEach(i -> i.setConsulta(null));
        }
        if (tratamientos != null) {
            tratamientos.forEach(i -> i.setConsulta(this));
        }
        this.tratamientos = tratamientos;
    }

    public Consulta tratamientos(Set<Tratamiento> tratamientos) {
        this.setTratamientos(tratamientos);
        return this;
    }

    public Consulta addTratamiento(Tratamiento tratamiento) {
        this.tratamientos.add(tratamiento);
        tratamiento.setConsulta(this);
        return this;
    }

    public Consulta removeTratamiento(Tratamiento tratamiento) {
        this.tratamientos.remove(tratamiento);
        tratamiento.setConsulta(null);
        return this;
    }

    public HistorialClinico getHistorialClinico() {
        return this.historialClinico;
    }

    public void setHistorialClinico(HistorialClinico historialClinico) {
        this.historialClinico = historialClinico;
    }

    public Consulta historialClinico(HistorialClinico historialClinico) {
        this.setHistorialClinico(historialClinico);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Consulta)) {
            return false;
        }
        return getId() != null && getId().equals(((Consulta) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Consulta{" +
            "id=" + getId() +
            ", sintomas='" + getSintomas() + "'" +
            ", diagnostico='" + getDiagnostico() + "'" +
            ", notas='" + getNotas() + "'" +
            ", fechaConsulta='" + getFechaConsulta() + "'" +
            "}";
    }
}
