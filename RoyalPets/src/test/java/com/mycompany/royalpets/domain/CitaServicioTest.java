package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaServicioTestSamples.*;
import static com.mycompany.royalpets.domain.EmpleadoTestSamples.*;
import static com.mycompany.royalpets.domain.MascotaTestSamples.*;
import static com.mycompany.royalpets.domain.ServicioMascotaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CitaServicioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CitaServicio.class);
        CitaServicio citaServicio1 = getCitaServicioSample1();
        CitaServicio citaServicio2 = new CitaServicio();
        assertThat(citaServicio1).isNotEqualTo(citaServicio2);

        citaServicio2.setId(citaServicio1.getId());
        assertThat(citaServicio1).isEqualTo(citaServicio2);

        citaServicio2 = getCitaServicioSample2();
        assertThat(citaServicio1).isNotEqualTo(citaServicio2);
    }

    @Test
    void servicioMascotaTest() {
        CitaServicio citaServicio = getCitaServicioRandomSampleGenerator();
        ServicioMascota servicioMascotaBack = getServicioMascotaRandomSampleGenerator();

        citaServicio.addServicioMascota(servicioMascotaBack);
        assertThat(citaServicio.getServicioMascotas()).containsOnly(servicioMascotaBack);
        assertThat(servicioMascotaBack.getCitaServicio()).isEqualTo(citaServicio);

        citaServicio.removeServicioMascota(servicioMascotaBack);
        assertThat(citaServicio.getServicioMascotas()).doesNotContain(servicioMascotaBack);
        assertThat(servicioMascotaBack.getCitaServicio()).isNull();

        citaServicio.servicioMascotas(new HashSet<>(Set.of(servicioMascotaBack)));
        assertThat(citaServicio.getServicioMascotas()).containsOnly(servicioMascotaBack);
        assertThat(servicioMascotaBack.getCitaServicio()).isEqualTo(citaServicio);

        citaServicio.setServicioMascotas(new HashSet<>());
        assertThat(citaServicio.getServicioMascotas()).doesNotContain(servicioMascotaBack);
        assertThat(servicioMascotaBack.getCitaServicio()).isNull();
    }

    @Test
    void mascotaTest() {
        CitaServicio citaServicio = getCitaServicioRandomSampleGenerator();
        Mascota mascotaBack = getMascotaRandomSampleGenerator();

        citaServicio.setMascota(mascotaBack);
        assertThat(citaServicio.getMascota()).isEqualTo(mascotaBack);

        citaServicio.mascota(null);
        assertThat(citaServicio.getMascota()).isNull();
    }

    @Test
    void empleadoTest() {
        CitaServicio citaServicio = getCitaServicioRandomSampleGenerator();
        Empleado empleadoBack = getEmpleadoRandomSampleGenerator();

        citaServicio.setEmpleado(empleadoBack);
        assertThat(citaServicio.getEmpleado()).isEqualTo(empleadoBack);

        citaServicio.empleado(null);
        assertThat(citaServicio.getEmpleado()).isNull();
    }
}
