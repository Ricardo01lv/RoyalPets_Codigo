package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaMedicaTestSamples.*;
import static com.mycompany.royalpets.domain.ConsultaTestSamples.*;
import static com.mycompany.royalpets.domain.MascotaTestSamples.*;
import static com.mycompany.royalpets.domain.VeterinarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CitaMedicaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CitaMedica.class);
        CitaMedica citaMedica1 = getCitaMedicaSample1();
        CitaMedica citaMedica2 = new CitaMedica();
        assertThat(citaMedica1).isNotEqualTo(citaMedica2);

        citaMedica2.setId(citaMedica1.getId());
        assertThat(citaMedica1).isEqualTo(citaMedica2);

        citaMedica2 = getCitaMedicaSample2();
        assertThat(citaMedica1).isNotEqualTo(citaMedica2);
    }

    @Test
    void mascotaTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Mascota mascotaBack = getMascotaRandomSampleGenerator();

        citaMedica.setMascota(mascotaBack);
        assertThat(citaMedica.getMascota()).isEqualTo(mascotaBack);

        citaMedica.mascota(null);
        assertThat(citaMedica.getMascota()).isNull();
    }

    @Test
    void veterinarioTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Veterinario veterinarioBack = getVeterinarioRandomSampleGenerator();

        citaMedica.setVeterinario(veterinarioBack);
        assertThat(citaMedica.getVeterinario()).isEqualTo(veterinarioBack);

        citaMedica.veterinario(null);
        assertThat(citaMedica.getVeterinario()).isNull();
    }

    @Test
    void consultaTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Consulta consultaBack = getConsultaRandomSampleGenerator();

        citaMedica.setConsulta(consultaBack);
        assertThat(citaMedica.getConsulta()).isEqualTo(consultaBack);
        assertThat(consultaBack.getCitaMedica()).isEqualTo(citaMedica);

        citaMedica.consulta(null);
        assertThat(citaMedica.getConsulta()).isNull();
        assertThat(consultaBack.getCitaMedica()).isNull();
    }
}
