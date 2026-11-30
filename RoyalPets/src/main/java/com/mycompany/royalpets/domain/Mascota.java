package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.royalpets.domain.enumeration.Genero;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * A Mascota.
 */
@Entity
@Table(name = "mascota")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Mascota implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_mascota")
    @SequenceGenerator(name = "sequence_mascota", sequenceName = "sequence_mascota_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 20)
    @Column(name = "nombre", length = 20, nullable = false)
    private String nombre;

    @NotNull
    @Size(max = 20)
    @Column(name = "especie", length = 20, nullable = false)
    private String especie;

    @Size(max = 50)
    @Column(name = "raza", length = 50)
    private String raza;

    @NotNull
    @Column(name = "peso", nullable = false)
    private Float peso;

    @Size(max = 150)
    @Column(name = "url_foto", length = 150)
    private String urlFoto;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "genero", nullable = false)
    private Genero genero;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "mascota")
    @JsonIgnoreProperties(value = { "mascota", "veterinario", "consulta" }, allowSetters = true)
    private Set<CitaMedica> citaMedicas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "mascota")
    @JsonIgnoreProperties(value = { "servicioMascotas", "mascota", "empleado" }, allowSetters = true)
    private Set<CitaServicio> citaServicios = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "perfil", "mascotas" }, allowSetters = true)
    private Cliente cliente;

    @JsonIgnoreProperties(value = { "mascota", "consultas" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "mascota")
    private HistorialClinico historialClinico;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Mascota id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Mascota nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return this.especie;
    }

    public Mascota especie(String especie) {
        this.setEspecie(especie);
        return this;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return this.raza;
    }

    public Mascota raza(String raza) {
        this.setRaza(raza);
        return this;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public Float getPeso() {
        return this.peso;
    }

    public Mascota peso(Float peso) {
        this.setPeso(peso);
        return this;
    }

    public void setPeso(Float peso) {
        this.peso = peso;
    }

    public String getUrlFoto() {
        return this.urlFoto;
    }

    public Mascota urlFoto(String urlFoto) {
        this.setUrlFoto(urlFoto);
        return this;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public Mascota fechaNacimiento(LocalDate fechaNacimiento) {
        this.setFechaNacimiento(fechaNacimiento);
        return this;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Genero getGenero() {
        return this.genero;
    }

    public Mascota genero(Genero genero) {
        this.setGenero(genero);
        return this;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public Set<CitaMedica> getCitaMedicas() {
        return this.citaMedicas;
    }

    public void setCitaMedicas(Set<CitaMedica> citaMedicas) {
        if (this.citaMedicas != null) {
            this.citaMedicas.forEach(i -> i.setMascota(null));
        }
        if (citaMedicas != null) {
            citaMedicas.forEach(i -> i.setMascota(this));
        }
        this.citaMedicas = citaMedicas;
    }

    public Mascota citaMedicas(Set<CitaMedica> citaMedicas) {
        this.setCitaMedicas(citaMedicas);
        return this;
    }

    public Mascota addCitaMedica(CitaMedica citaMedica) {
        this.citaMedicas.add(citaMedica);
        citaMedica.setMascota(this);
        return this;
    }

    public Mascota removeCitaMedica(CitaMedica citaMedica) {
        this.citaMedicas.remove(citaMedica);
        citaMedica.setMascota(null);
        return this;
    }

    public Set<CitaServicio> getCitaServicios() {
        return this.citaServicios;
    }

    public void setCitaServicios(Set<CitaServicio> citaServicios) {
        if (this.citaServicios != null) {
            this.citaServicios.forEach(i -> i.setMascota(null));
        }
        if (citaServicios != null) {
            citaServicios.forEach(i -> i.setMascota(this));
        }
        this.citaServicios = citaServicios;
    }

    public Mascota citaServicios(Set<CitaServicio> citaServicios) {
        this.setCitaServicios(citaServicios);
        return this;
    }

    public Mascota addCitaServicio(CitaServicio citaServicio) {
        this.citaServicios.add(citaServicio);
        citaServicio.setMascota(this);
        return this;
    }

    public Mascota removeCitaServicio(CitaServicio citaServicio) {
        this.citaServicios.remove(citaServicio);
        citaServicio.setMascota(null);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Mascota cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public HistorialClinico getHistorialClinico() {
        return this.historialClinico;
    }

    public void setHistorialClinico(HistorialClinico historialClinico) {
        if (this.historialClinico != null) {
            this.historialClinico.setMascota(null);
        }
        if (historialClinico != null) {
            historialClinico.setMascota(this);
        }
        this.historialClinico = historialClinico;
    }

    public Mascota historialClinico(HistorialClinico historialClinico) {
        this.setHistorialClinico(historialClinico);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Mascota)) {
            return false;
        }
        return getId() != null && getId().equals(((Mascota) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Mascota{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", especie='" + getEspecie() + "'" +
            ", raza='" + getRaza() + "'" +
            ", peso=" + getPeso() +
            ", urlFoto='" + getUrlFoto() + "'" +
            ", fechaNacimiento='" + getFechaNacimiento() + "'" +
            ", genero='" + getGenero() + "'" +
            "}";
    }
}
