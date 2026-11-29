package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.ServicioMascotaTestSamples.*;
import static com.mycompany.royalpets.domain.ServicioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ServicioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Servicio.class);
        Servicio servicio1 = getServicioSample1();
        Servicio servicio2 = new Servicio();
        assertThat(servicio1).isNotEqualTo(servicio2);

        servicio2.setId(servicio1.getId());
        assertThat(servicio1).isEqualTo(servicio2);

        servicio2 = getServicioSample2();
        assertThat(servicio1).isNotEqualTo(servicio2);
    }

    @Test
    void servicioMascotaTest() {
        Servicio servicio = getServicioRandomSampleGenerator();
        ServicioMascota servicioMascotaBack = getServicioMascotaRandomSampleGenerator();

        servicio.addServicioMascota(servicioMascotaBack);
        assertThat(servicio.getServicioMascotas()).containsOnly(servicioMascotaBack);
        assertThat(servicioMascotaBack.getServicio()).isEqualTo(servicio);

        servicio.removeServicioMascota(servicioMascotaBack);
        assertThat(servicio.getServicioMascotas()).doesNotContain(servicioMascotaBack);
        assertThat(servicioMascotaBack.getServicio()).isNull();

        servicio.servicioMascotas(new HashSet<>(Set.of(servicioMascotaBack)));
        assertThat(servicio.getServicioMascotas()).containsOnly(servicioMascotaBack);
        assertThat(servicioMascotaBack.getServicio()).isEqualTo(servicio);

        servicio.setServicioMascotas(new HashSet<>());
        assertThat(servicio.getServicioMascotas()).doesNotContain(servicioMascotaBack);
        assertThat(servicioMascotaBack.getServicio()).isNull();
    }
}
