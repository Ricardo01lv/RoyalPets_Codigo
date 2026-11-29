package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A TipoDocumento.
 */
@Entity
@Table(name = "tipo_documento")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TipoDocumento implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_tipo_documento")
    @SequenceGenerator(name = "sequence_tipo_documento", sequenceName = "sequence_tipo_documento_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "nombre_tipo", length = 30, nullable = false, unique = true)
    private String nombreTipo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tipoDocumento")
    @JsonIgnoreProperties(value = { "user", "tipoDocumento", "empleado", "veterinario", "cliente" }, allowSetters = true)
    private Set<Perfil> perfils = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TipoDocumento id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreTipo() {
        return this.nombreTipo;
    }

    public TipoDocumento nombreTipo(String nombreTipo) {
        this.setNombreTipo(nombreTipo);
        return this;
    }

    public void setNombreTipo(String nombreTipo) {
        this.nombreTipo = nombreTipo;
    }

    public Set<Perfil> getPerfils() {
        return this.perfils;
    }

    public void setPerfils(Set<Perfil> perfils) {
        if (this.perfils != null) {
            this.perfils.forEach(i -> i.setTipoDocumento(null));
        }
        if (perfils != null) {
            perfils.forEach(i -> i.setTipoDocumento(this));
        }
        this.perfils = perfils;
    }

    public TipoDocumento perfils(Set<Perfil> perfils) {
        this.setPerfils(perfils);
        return this;
    }

    public TipoDocumento addPerfil(Perfil perfil) {
        this.perfils.add(perfil);
        perfil.setTipoDocumento(this);
        return this;
    }

    public TipoDocumento removePerfil(Perfil perfil) {
        this.perfils.remove(perfil);
        perfil.setTipoDocumento(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TipoDocumento)) {
            return false;
        }
        return getId() != null && getId().equals(((TipoDocumento) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TipoDocumento{" +
            "id=" + getId() +
            ", nombreTipo='" + getNombreTipo() + "'" +
            "}";
    }
}
