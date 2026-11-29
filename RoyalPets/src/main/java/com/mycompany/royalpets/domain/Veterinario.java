package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.royalpets.domain.enumeration.Estado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

/**
 * A Veterinario.
 */
@Entity
@Table(name = "veterinario")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Veterinario implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_veterinario")
    @SequenceGenerator(name = "sequence_veterinario", sequenceName = "sequence_veterinario_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "licencia_profesional", length = 50, nullable = false, unique = true)
    private String licenciaProfesional;

    @NotNull
    @Size(max = 50)
    @Column(name = "especialidad", length = 50, nullable = false)
    private String especialidad;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @NotNull
    @Column(name = "hora_inicio_jornada", nullable = false)
    private LocalTime horaInicioJornada;

    @NotNull
    @Column(name = "hora_fin_jornada", nullable = false)
    private LocalTime horaFinJornada;

    @NotNull
    @Size(max = 50)
    @Column(name = "dias_atencion", length = 50, nullable = false)
    private String diasAtencion;

    @NotNull
    @Column(name = "duracion_cita", nullable = false)
    private Integer duracionCita;

    @JsonIgnoreProperties(value = { "user", "tipoDocumento", "empleado", "veterinario", "cliente" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Perfil perfil;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "veterinario")
    @JsonIgnoreProperties(value = { "mascota", "veterinario", "consulta" }, allowSetters = true)
    private Set<CitaMedica> citaMedicas = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Veterinario id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLicenciaProfesional() {
        return this.licenciaProfesional;
    }

    public Veterinario licenciaProfesional(String licenciaProfesional) {
        this.setLicenciaProfesional(licenciaProfesional);
        return this;
    }

    public void setLicenciaProfesional(String licenciaProfesional) {
        this.licenciaProfesional = licenciaProfesional;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public Veterinario especialidad(String especialidad) {
        this.setEspecialidad(especialidad);
        return this;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public Veterinario estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public LocalTime getHoraInicioJornada() {
        return this.horaInicioJornada;
    }

    public Veterinario horaInicioJornada(LocalTime horaInicioJornada) {
        this.setHoraInicioJornada(horaInicioJornada);
        return this;
    }

    public void setHoraInicioJornada(LocalTime horaInicioJornada) {
        this.horaInicioJornada = horaInicioJornada;
    }

    public LocalTime getHoraFinJornada() {
        return this.horaFinJornada;
    }

    public Veterinario horaFinJornada(LocalTime horaFinJornada) {
        this.setHoraFinJornada(horaFinJornada);
        return this;
    }

    public void setHoraFinJornada(LocalTime horaFinJornada) {
        this.horaFinJornada = horaFinJornada;
    }

    public String getDiasAtencion() {
        return this.diasAtencion;
    }

    public Veterinario diasAtencion(String diasAtencion) {
        this.setDiasAtencion(diasAtencion);
        return this;
    }

    public void setDiasAtencion(String diasAtencion) {
        this.diasAtencion = diasAtencion;
    }

    public Integer getDuracionCita() {
        return this.duracionCita;
    }

    public Veterinario duracionCita(Integer duracionCita) {
        this.setDuracionCita(duracionCita);
        return this;
    }

    public void setDuracionCita(Integer duracionCita) {
        this.duracionCita = duracionCita;
    }

    public Perfil getPerfil() {
        return this.perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Veterinario perfil(Perfil perfil) {
        this.setPerfil(perfil);
        return this;
    }

    public Set<CitaMedica> getCitaMedicas() {
        return this.citaMedicas;
    }

    public void setCitaMedicas(Set<CitaMedica> citaMedicas) {
        if (this.citaMedicas != null) {
            this.citaMedicas.forEach(i -> i.setVeterinario(null));
        }
        if (citaMedicas != null) {
            citaMedicas.forEach(i -> i.setVeterinario(this));
        }
        this.citaMedicas = citaMedicas;
    }

    public Veterinario citaMedicas(Set<CitaMedica> citaMedicas) {
        this.setCitaMedicas(citaMedicas);
        return this;
    }

    public Veterinario addCitaMedica(CitaMedica citaMedica) {
        this.citaMedicas.add(citaMedica);
        citaMedica.setVeterinario(this);
        return this;
    }

    public Veterinario removeCitaMedica(CitaMedica citaMedica) {
        this.citaMedicas.remove(citaMedica);
        citaMedica.setVeterinario(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Veterinario)) {
            return false;
        }
        return getId() != null && getId().equals(((Veterinario) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Veterinario{" +
            "id=" + getId() +
            ", licenciaProfesional='" + getLicenciaProfesional() + "'" +
            ", especialidad='" + getEspecialidad() + "'" +
            ", estado='" + getEstado() + "'" +
            ", horaInicioJornada='" + getHoraInicioJornada() + "'" +
            ", horaFinJornada='" + getHoraFinJornada() + "'" +
            ", diasAtencion='" + getDiasAtencion() + "'" +
            ", duracionCita=" + getDuracionCita() +
            "}";
    }
}
