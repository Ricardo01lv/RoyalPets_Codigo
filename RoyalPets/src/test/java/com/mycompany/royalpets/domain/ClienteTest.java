package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.ClienteTestSamples.*;
import static com.mycompany.royalpets.domain.MascotaTestSamples.*;
import static com.mycompany.royalpets.domain.PerfilTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cliente.class);
        Cliente cliente1 = getClienteSample1();
        Cliente cliente2 = new Cliente();
        assertThat(cliente1).isNotEqualTo(cliente2);

        cliente2.setId(cliente1.getId());
        assertThat(cliente1).isEqualTo(cliente2);

        cliente2 = getClienteSample2();
        assertThat(cliente1).isNotEqualTo(cliente2);
    }

    @Test
    void perfilTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Perfil perfilBack = getPerfilRandomSampleGenerator();

        cliente.setPerfil(perfilBack);
        assertThat(cliente.getPerfil()).isEqualTo(perfilBack);

        cliente.perfil(null);
        assertThat(cliente.getPerfil()).isNull();
    }

    @Test
    void mascotaTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Mascota mascotaBack = getMascotaRandomSampleGenerator();

        cliente.addMascota(mascotaBack);
        assertThat(cliente.getMascotas()).containsOnly(mascotaBack);
        assertThat(mascotaBack.getCliente()).isEqualTo(cliente);

        cliente.removeMascota(mascotaBack);
        assertThat(cliente.getMascotas()).doesNotContain(mascotaBack);
        assertThat(mascotaBack.getCliente()).isNull();

        cliente.mascotas(new HashSet<>(Set.of(mascotaBack)));
        assertThat(cliente.getMascotas()).containsOnly(mascotaBack);
        assertThat(mascotaBack.getCliente()).isEqualTo(cliente);

        cliente.setMascotas(new HashSet<>());
        assertThat(cliente.getMascotas()).doesNotContain(mascotaBack);
        assertThat(mascotaBack.getCliente()).isNull();
    }
}
