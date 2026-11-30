package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.royalpets.domain.enumeration.EstadoAgenda;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

/**
 * A CitaServicio.
 */
@Entity
@Table(name = "cita_servicio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaServicio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_cita_servicio")
    @SequenceGenerator(name = "sequence_cita_servicio", sequenceName = "sequence_cita_servicio_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_cita", nullable = false)
    private LocalDate fechaCita;

    @NotNull
    @Column(name = "hora_cita", nullable = false)
    private LocalTime horaCita;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoAgenda estado;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "citaServicio")
    @JsonIgnoreProperties(value = { "servicio", "citaServicio" }, allowSetters = true)
    private Set<ServicioMascota> servicioMascotas = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "citaMedicas", "citaServicios", "cliente", "historialClinico" }, allowSetters = true)
    private Mascota mascota;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "perfil", "citaServicios" }, allowSetters = true)
    private Empleado empleado;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CitaServicio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaCita() {
        return this.fechaCita;
    }

    public CitaServicio fechaCita(LocalDate fechaCita) {
        this.setFechaCita(fechaCita);
        return this;
    }

    public void setFechaCita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
    }

    public LocalTime getHoraCita() {
        return this.horaCita;
    }

    public CitaServicio horaCita(LocalTime horaCita) {
        this.setHoraCita(horaCita);
        return this;
    }

    public void setHoraCita(LocalTime horaCita) {
        this.horaCita = horaCita;
    }

    public EstadoAgenda getEstado() {
        return this.estado;
    }

    public CitaServicio estado(EstadoAgenda estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoAgenda estado) {
        this.estado = estado;
    }

    public Set<ServicioMascota> getServicioMascotas() {
        return this.servicioMascotas;
    }

    public void setServicioMascotas(Set<ServicioMascota> servicioMascotas) {
        if (this.servicioMascotas != null) {
            this.servicioMascotas.forEach(i -> i.setCitaServicio(null));
        }
        if (servicioMascotas != null) {
            servicioMascotas.forEach(i -> i.setCitaServicio(this));
        }
        this.servicioMascotas = servicioMascotas;
    }

    public CitaServicio servicioMascotas(Set<ServicioMascota> servicioMascotas) {
        this.setServicioMascotas(servicioMascotas);
        return this;
    }

    public CitaServicio addServicioMascota(ServicioMascota servicioMascota) {
        this.servicioMascotas.add(servicioMascota);
        servicioMascota.setCitaServicio(this);
        return this;
    }

    public CitaServicio removeServicioMascota(ServicioMascota servicioMascota) {
        this.servicioMascotas.remove(servicioMascota);
        servicioMascota.setCitaServicio(null);
        return this;
    }

    public Mascota getMascota() {
        return this.mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public CitaServicio mascota(Mascota mascota) {
        this.setMascota(mascota);
        return this;
    }

    public Empleado getEmpleado() {
        return this.empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public CitaServicio empleado(Empleado empleado) {
        this.setEmpleado(empleado);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CitaServicio)) {
            return false;
        }
        return getId() != null && getId().equals(((CitaServicio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaServicio{" +
            "id=" + getId() +
            ", fechaCita='" + getFechaCita() + "'" +
            ", horaCita='" + getHoraCita() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
