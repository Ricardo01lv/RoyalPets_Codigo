package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaMedicaTestSamples.*;
import static com.mycompany.royalpets.domain.CitaServicioTestSamples.*;
import static com.mycompany.royalpets.domain.ClienteTestSamples.*;
import static com.mycompany.royalpets.domain.HistorialClinicoTestSamples.*;
import static com.mycompany.royalpets.domain.MascotaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MascotaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Mascota.class);
        Mascota mascota1 = getMascotaSample1();
        Mascota mascota2 = new Mascota();
        assertThat(mascota1).isNotEqualTo(mascota2);

        mascota2.setId(mascota1.getId());
        assertThat(mascota1).isEqualTo(mascota2);

        mascota2 = getMascotaSample2();
        assertThat(mascota1).isNotEqualTo(mascota2);
    }

    @Test
    void citaMedicaTest() {
        Mascota mascota = getMascotaRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        mascota.addCitaMedica(citaMedicaBack);
        assertThat(mascota.getCitaMedicas()).containsOnly(citaMedicaBack);
        assertThat(citaMedicaBack.getMascota()).isEqualTo(mascota);

        mascota.removeCitaMedica(citaMedicaBack);
        assertThat(mascota.getCitaMedicas()).doesNotContain(citaMedicaBack);
        assertThat(citaMedicaBack.getMascota()).isNull();

        mascota.citaMedicas(new HashSet<>(Set.of(citaMedicaBack)));
        assertThat(mascota.getCitaMedicas()).containsOnly(citaMedicaBack);
        assertThat(citaMedicaBack.getMascota()).isEqualTo(mascota);

        mascota.setCitaMedicas(new HashSet<>());
        assertThat(mascota.getCitaMedicas()).doesNotContain(citaMedicaBack);
        assertThat(citaMedicaBack.getMascota()).isNull();
    }

    @Test
    void citaServicioTest() {
        Mascota mascota = getMascotaRandomSampleGenerator();
        CitaServicio citaServicioBack = getCitaServicioRandomSampleGenerator();

        mascota.addCitaServicio(citaServicioBack);
        assertThat(mascota.getCitaServicios()).containsOnly(citaServicioBack);
        assertThat(citaServicioBack.getMascota()).isEqualTo(mascota);

        mascota.removeCitaServicio(citaServicioBack);
        assertThat(mascota.getCitaServicios()).doesNotContain(citaServicioBack);
        assertThat(citaServicioBack.getMascota()).isNull();

        mascota.citaServicios(new HashSet<>(Set.of(citaServicioBack)));
        assertThat(mascota.getCitaServicios()).containsOnly(citaServicioBack);
        assertThat(citaServicioBack.getMascota()).isEqualTo(mascota);

        mascota.setCitaServicios(new HashSet<>());
        assertThat(mascota.getCitaServicios()).doesNotContain(citaServicioBack);
        assertThat(citaServicioBack.getMascota()).isNull();
    }

    @Test
    void clienteTest() {
        Mascota mascota = getMascotaRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        mascota.setCliente(clienteBack);
        assertThat(mascota.getCliente()).isEqualTo(clienteBack);

        mascota.cliente(null);
        assertThat(mascota.getCliente()).isNull();
    }

    @Test
    void historialClinicoTest() {
        Mascota mascota = getMascotaRandomSampleGenerator();
        HistorialClinico historialClinicoBack = getHistorialClinicoRandomSampleGenerator();

        mascota.setHistorialClinico(historialClinicoBack);
        assertThat(mascota.getHistorialClinico()).isEqualTo(historialClinicoBack);
        assertThat(historialClinicoBack.getMascota()).isEqualTo(mascota);

        mascota.historialClinico(null);
        assertThat(mascota.getHistorialClinico()).isNull();
        assertThat(historialClinicoBack.getMascota()).isNull();
    }
}
