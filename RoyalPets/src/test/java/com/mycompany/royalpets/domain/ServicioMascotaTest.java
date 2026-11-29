package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaServicioTestSamples.*;
import static com.mycompany.royalpets.domain.ServicioMascotaTestSamples.*;
import static com.mycompany.royalpets.domain.ServicioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ServicioMascotaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ServicioMascota.class);
        ServicioMascota servicioMascota1 = getServicioMascotaSample1();
        ServicioMascota servicioMascota2 = new ServicioMascota();
        assertThat(servicioMascota1).isNotEqualTo(servicioMascota2);

        servicioMascota2.setId(servicioMascota1.getId());
        assertThat(servicioMascota1).isEqualTo(servicioMascota2);

        servicioMascota2 = getServicioMascotaSample2();
        assertThat(servicioMascota1).isNotEqualTo(servicioMascota2);
    }

    @Test
    void servicioTest() {
        ServicioMascota servicioMascota = getServicioMascotaRandomSampleGenerator();
        Servicio servicioBack = getServicioRandomSampleGenerator();

        servicioMascota.setServicio(servicioBack);
        assertThat(servicioMascota.getServicio()).isEqualTo(servicioBack);

        servicioMascota.servicio(null);
        assertThat(servicioMascota.getServicio()).isNull();
    }

    @Test
    void citaServicioTest() {
        ServicioMascota servicioMascota = getServicioMascotaRandomSampleGenerator();
        CitaServicio citaServicioBack = getCitaServicioRandomSampleGenerator();

        servicioMascota.setCitaServicio(citaServicioBack);
        assertThat(servicioMascota.getCitaServicio()).isEqualTo(citaServicioBack);

        servicioMascota.citaServicio(null);
        assertThat(servicioMascota.getCitaServicio()).isNull();
    }
}
