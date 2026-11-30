package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * A CitaMedica.
 */
@Entity
@Table(name = "cita_medica")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaMedica implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_cita_medica")
    @SequenceGenerator(name = "sequence_cita_medica", sequenceName = "sequence_cita_medica_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_cita", nullable = false)
    private LocalDate fechaCita;

    @NotNull
    @Size(max = 150)
    @Column(name = "motivo_cita", length = 150, nullable = false)
    private String motivoCita;

    @NotNull
    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @NotNull
    @Column(name = "hora_fin", nullable = false)
    private LocalTime horaFin;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoAgenda estado;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "citaMedicas", "citaServicios", "cliente", "historialClinico" }, allowSetters = true)
    private Mascota mascota;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "perfil", "citaMedicas" }, allowSetters = true)
    private Veterinario veterinario;

    @JsonIgnoreProperties(value = { "citaMedica", "tratamientos", "historialClinico" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "citaMedica")
    private Consulta consulta;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CitaMedica id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaCita() {
        return this.fechaCita;
    }

    public CitaMedica fechaCita(LocalDate fechaCita) {
        this.setFechaCita(fechaCita);
        return this;
    }

    public void setFechaCita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
    }

    public String getMotivoCita() {
        return this.motivoCita;
    }

    public CitaMedica motivoCita(String motivoCita) {
        this.setMotivoCita(motivoCita);
        return this;
    }

    public void setMotivoCita(String motivoCita) {
        this.motivoCita = motivoCita;
    }

    public LocalTime getHoraInicio() {
        return this.horaInicio;
    }

    public CitaMedica horaInicio(LocalTime horaInicio) {
        this.setHoraInicio(horaInicio);
        return this;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return this.horaFin;
    }

    public CitaMedica horaFin(LocalTime horaFin) {
        this.setHoraFin(horaFin);
        return this;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public EstadoAgenda getEstado() {
        return this.estado;
    }

    public CitaMedica estado(EstadoAgenda estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoAgenda estado) {
        this.estado = estado;
    }

    public Mascota getMascota() {
        return this.mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public CitaMedica mascota(Mascota mascota) {
        this.setMascota(mascota);
        return this;
    }

    public Veterinario getVeterinario() {
        return this.veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public CitaMedica veterinario(Veterinario veterinario) {
        this.setVeterinario(veterinario);
        return this;
    }

    public Consulta getConsulta() {
        return this.consulta;
    }

    public void setConsulta(Consulta consulta) {
        if (this.consulta != null) {
            this.consulta.setCitaMedica(null);
        }
        if (consulta != null) {
            consulta.setCitaMedica(this);
        }
        this.consulta = consulta;
    }

    public CitaMedica consulta(Consulta consulta) {
        this.setConsulta(consulta);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CitaMedica)) {
            return false;
        }
        return getId() != null && getId().equals(((CitaMedica) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaMedica{" +
            "id=" + getId() +
            ", fechaCita='" + getFechaCita() + "'" +
            ", motivoCita='" + getMotivoCita() + "'" +
            ", horaInicio='" + getHoraInicio() + "'" +
            ", horaFin='" + getHoraFin() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
