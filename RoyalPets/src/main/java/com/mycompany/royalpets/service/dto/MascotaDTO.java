package com.mycompany.royalpets.service.dto;

import com.mycompany.royalpets.domain.enumeration.Genero;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.royalpets.domain.Mascota} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MascotaDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 20)
    private String nombre;

    @NotNull
    @Size(max = 20)
    private String especie;

    @Size(max = 50)
    private String raza;

    @NotNull
    private Float peso;

    @Size(max = 150)
    private String urlFoto;

    private LocalDate fechaNacimiento;

    @NotNull
    private Genero genero;

    @NotNull
    private ClienteDTO cliente;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public Float getPeso() {
        return peso;
    }

    public void setPeso(Float peso) {
        this.peso = peso;
    }

    public String getUrlFoto() {
        return urlFoto;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MascotaDTO)) {
            return false;
        }

        MascotaDTO mascotaDTO = (MascotaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mascotaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MascotaDTO{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", especie='" + getEspecie() + "'" +
            ", raza='" + getRaza() + "'" +
            ", peso=" + getPeso() +
            ", urlFoto='" + getUrlFoto() + "'" +
            ", fechaNacimiento='" + getFechaNacimiento() + "'" +
            ", genero='" + getGenero() + "'" +
            ", cliente=" + getCliente() +
            "}";
    }
}
