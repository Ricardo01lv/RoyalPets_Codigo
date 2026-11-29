package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.royalpets.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Empleado.
 */
@Entity
@Table(name = "empleado")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Empleado implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_empleado")
    @SequenceGenerator(name = "sequence_empleado", sequenceName = "sequence_empleado_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "codigo_empleado", length = 30, nullable = false, unique = true)
    private String codigoEmpleado;

    @NotNull
    @Size(max = 100)
    @Column(name = "cargo", length = 100, nullable = false)
    private String cargo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @JsonIgnoreProperties(value = { "user", "tipoDocumento", "empleado", "veterinario", "cliente" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Perfil perfil;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "empleado")
    @JsonIgnoreProperties(value = { "servicioMascotas", "mascota", "empleado" }, allowSetters = true)
    private Set<CitaServicio> citaServicios = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Empleado id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoEmpleado() {
        return this.codigoEmpleado;
    }

    public Empleado codigoEmpleado(String codigoEmpleado) {
        this.setCodigoEmpleado(codigoEmpleado);
        return this;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getCargo() {
        return this.cargo;
    }

    public Empleado cargo(String cargo) {
        this.setCargo(cargo);
        return this;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public Empleado estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Perfil getPerfil() {
        return this.perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Empleado perfil(Perfil perfil) {
        this.setPerfil(perfil);
        return this;
    }

    public Set<CitaServicio> getCitaServicios() {
        return this.citaServicios;
    }

    public void setCitaServicios(Set<CitaServicio> citaServicios) {
        if (this.citaServicios != null) {
            this.citaServicios.forEach(i -> i.setEmpleado(null));
        }
        if (citaServicios != null) {
            citaServicios.forEach(i -> i.setEmpleado(this));
        }
        this.citaServicios = citaServicios;
    }

    public Empleado citaServicios(Set<CitaServicio> citaServicios) {
        this.setCitaServicios(citaServicios);
        return this;
    }

    public Empleado addCitaServicio(CitaServicio citaServicio) {
        this.citaServicios.add(citaServicio);
        citaServicio.setEmpleado(this);
        return this;
    }

    public Empleado removeCitaServicio(CitaServicio citaServicio) {
        this.citaServicios.remove(citaServicio);
        citaServicio.setEmpleado(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Empleado)) {
            return false;
        }
        return getId() != null && getId().equals(((Empleado) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Empleado{" +
            "id=" + getId() +
            ", codigoEmpleado='" + getCodigoEmpleado() + "'" +
            ", cargo='" + getCargo() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
