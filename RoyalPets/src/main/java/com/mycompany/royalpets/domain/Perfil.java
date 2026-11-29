package com.mycompany.royalpets.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;

/**
 * A Perfil.
 */
@Entity
@Table(name = "perfil")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Perfil implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence_perfil")
    @SequenceGenerator(name = "sequence_perfil", sequenceName = "sequence_perfil_id", allocationSize = 1, initialValue = 1000)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 20)
    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;

    @NotNull
    @Size(max = 50)
    @Column(name = "primer_nombre", length = 50, nullable = false)
    private String primerNombre;

    @Size(max = 50)
    @Column(name = "segundo_nombre", length = 50)
    private String segundoNombre;

    @NotNull
    @Size(max = 50)
    @Column(name = "primer_apellido", length = 50, nullable = false)
    private String primerApellido;

    @Size(max = 50)
    @Column(name = "segundo_apellido", length = 50)
    private String segundoApellido;

    @NotNull
    @Size(max = 30)
    @Column(name = "numero_documento", length = 30, nullable = false, unique = true)
    private String numeroDocumento;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private User user;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "perfils" }, allowSetters = true)
    private TipoDocumento tipoDocumento;

    @JsonIgnoreProperties(value = { "perfil", "citaServicios" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "perfil")
    private Empleado empleado;

    @JsonIgnoreProperties(value = { "perfil", "citaMedicas" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "perfil")
    private Veterinario veterinario;

    @JsonIgnoreProperties(value = { "perfil", "mascotas" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "perfil")
    private Cliente cliente;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Perfil id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public Perfil telefono(String telefono) {
        this.setTelefono(telefono);
        return this;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPrimerNombre() {
        return this.primerNombre;
    }

    public Perfil primerNombre(String primerNombre) {
        this.setPrimerNombre(primerNombre);
        return this;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return this.segundoNombre;
    }

    public Perfil segundoNombre(String segundoNombre) {
        this.setSegundoNombre(segundoNombre);
        return this;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return this.primerApellido;
    }

    public Perfil primerApellido(String primerApellido) {
        this.setPrimerApellido(primerApellido);
        return this;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return this.segundoApellido;
    }

    public Perfil segundoApellido(String segundoApellido) {
        this.setSegundoApellido(segundoApellido);
        return this;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getNumeroDocumento() {
        return this.numeroDocumento;
    }

    public Perfil numeroDocumento(String numeroDocumento) {
        this.setNumeroDocumento(numeroDocumento);
        return this;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Perfil user(User user) {
        this.setUser(user);
        return this;
    }

    public TipoDocumento getTipoDocumento() {
        return this.tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Perfil tipoDocumento(TipoDocumento tipoDocumento) {
        this.setTipoDocumento(tipoDocumento);
        return this;
    }

    public Empleado getEmpleado() {
        return this.empleado;
    }

    public void setEmpleado(Empleado empleado) {
        if (this.empleado != null) {
            this.empleado.setPerfil(null);
        }
        if (empleado != null) {
            empleado.setPerfil(this);
        }
        this.empleado = empleado;
    }

    public Perfil empleado(Empleado empleado) {
        this.setEmpleado(empleado);
        return this;
    }

    public Veterinario getVeterinario() {
        return this.veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        if (this.veterinario != null) {
            this.veterinario.setPerfil(null);
        }
        if (veterinario != null) {
            veterinario.setPerfil(this);
        }
        this.veterinario = veterinario;
    }

    public Perfil veterinario(Veterinario veterinario) {
        this.setVeterinario(veterinario);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        if (this.cliente != null) {
            this.cliente.setPerfil(null);
        }
        if (cliente != null) {
            cliente.setPerfil(this);
        }
        this.cliente = cliente;
    }

    public Perfil cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Perfil)) {
            return false;
        }
        return getId() != null && getId().equals(((Perfil) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Perfil{" +
            "id=" + getId() +
            ", telefono='" + getTelefono() + "'" +
            ", primerNombre='" + getPrimerNombre() + "'" +
            ", segundoNombre='" + getSegundoNombre() + "'" +
            ", primerApellido='" + getPrimerApellido() + "'" +
            ", segundoApellido='" + getSegundoApellido() + "'" +
            ", numeroDocumento='" + getNumeroDocumento() + "'" +
            "}";
    }
}
