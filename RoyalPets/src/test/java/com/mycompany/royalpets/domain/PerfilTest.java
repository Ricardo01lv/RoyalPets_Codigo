package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.ClienteTestSamples.*;
import static com.mycompany.royalpets.domain.EmpleadoTestSamples.*;
import static com.mycompany.royalpets.domain.PerfilTestSamples.*;
import static com.mycompany.royalpets.domain.TipoDocumentoTestSamples.*;
import static com.mycompany.royalpets.domain.VeterinarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PerfilTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Perfil.class);
        Perfil perfil1 = getPerfilSample1();
        Perfil perfil2 = new Perfil();
        assertThat(perfil1).isNotEqualTo(perfil2);

        perfil2.setId(perfil1.getId());
        assertThat(perfil1).isEqualTo(perfil2);

        perfil2 = getPerfilSample2();
        assertThat(perfil1).isNotEqualTo(perfil2);
    }

    @Test
    void tipoDocumentoTest() {
        Perfil perfil = getPerfilRandomSampleGenerator();
        TipoDocumento tipoDocumentoBack = getTipoDocumentoRandomSampleGenerator();

        perfil.setTipoDocumento(tipoDocumentoBack);
        assertThat(perfil.getTipoDocumento()).isEqualTo(tipoDocumentoBack);

        perfil.tipoDocumento(null);
        assertThat(perfil.getTipoDocumento()).isNull();
    }

    @Test
    void empleadoTest() {
        Perfil perfil = getPerfilRandomSampleGenerator();
        Empleado empleadoBack = getEmpleadoRandomSampleGenerator();

        perfil.setEmpleado(empleadoBack);
        assertThat(perfil.getEmpleado()).isEqualTo(empleadoBack);
        assertThat(empleadoBack.getPerfil()).isEqualTo(perfil);

        perfil.empleado(null);
        assertThat(perfil.getEmpleado()).isNull();
        assertThat(empleadoBack.getPerfil()).isNull();
    }

    @Test
    void veterinarioTest() {
        Perfil perfil = getPerfilRandomSampleGenerator();
        Veterinario veterinarioBack = getVeterinarioRandomSampleGenerator();

        perfil.setVeterinario(veterinarioBack);
        assertThat(perfil.getVeterinario()).isEqualTo(veterinarioBack);
        assertThat(veterinarioBack.getPerfil()).isEqualTo(perfil);

        perfil.veterinario(null);
        assertThat(perfil.getVeterinario()).isNull();
        assertThat(veterinarioBack.getPerfil()).isNull();
    }

    @Test
    void clienteTest() {
        Perfil perfil = getPerfilRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        perfil.setCliente(clienteBack);
        assertThat(perfil.getCliente()).isEqualTo(clienteBack);
        assertThat(clienteBack.getPerfil()).isEqualTo(perfil);

        perfil.cliente(null);
        assertThat(perfil.getCliente()).isNull();
        assertThat(clienteBack.getPerfil()).isNull();
    }
}
