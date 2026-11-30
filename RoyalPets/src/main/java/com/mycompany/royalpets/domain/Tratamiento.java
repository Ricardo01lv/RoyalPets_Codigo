package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;

/**
 * A Tratamiento.
 */
@Entity
@Table(name = "tratamiento")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Tratamiento implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_tratamiento")
    @SequenceGenerator(name = "sequence_tratamiento", sequenceName = "sequence_tratamiento_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "medicina", length = 150, nullable = false)
    private String medicina;

    @NotNull
    @Size(max = 200)
    @Column(name = "indicaciones", length = 200, nullable = false)
    private String indicaciones;

    @NotNull
    @Size(max = 100)
    @Column(name = "duracion", length = 100, nullable = false)
    private String duracion;

    @Lob
    @Column(name = "observaciones")
    private String observaciones;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "citaMedica", "tratamientos", "historialClinico" }, allowSetters = true)
    private Consulta consulta;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Tratamiento id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicina() {
        return this.medicina;
    }

    public Tratamiento medicina(String medicina) {
        this.setMedicina(medicina);
        return this;
    }

    public void setMedicina(String medicina) {
        this.medicina = medicina;
    }

    public String getIndicaciones() {
        return this.indicaciones;
    }

    public Tratamiento indicaciones(String indicaciones) {
        this.setIndicaciones(indicaciones);
        return this;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public String getDuracion() {
        return this.duracion;
    }

    public Tratamiento duracion(String duracion) {
        this.setDuracion(duracion);
        return this;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Tratamiento observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Consulta getConsulta() {
        return this.consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public Tratamiento consulta(Consulta consulta) {
        this.setConsulta(consulta);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tratamiento)) {
            return false;
        }
        return getId() != null && getId().equals(((Tratamiento) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tratamiento{" +
            "id=" + getId() +
            ", medicina='" + getMedicina() + "'" +
            ", indicaciones='" + getIndicaciones() + "'" +
            ", duracion='" + getDuracion() + "'" +
            ", observaciones='" + getObservaciones() + "'" +
            "}";
    }
}
