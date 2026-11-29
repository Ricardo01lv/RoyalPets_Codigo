package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.ConsultaTestSamples.*;
import static com.mycompany.royalpets.domain.HistorialClinicoTestSamples.*;
import static com.mycompany.royalpets.domain.MascotaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class HistorialClinicoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HistorialClinico.class);
        HistorialClinico historialClinico1 = getHistorialClinicoSample1();
        HistorialClinico historialClinico2 = new HistorialClinico();
        assertThat(historialClinico1).isNotEqualTo(historialClinico2);

        historialClinico2.setId(historialClinico1.getId());
        assertThat(historialClinico1).isEqualTo(historialClinico2);

        historialClinico2 = getHistorialClinicoSample2();
        assertThat(historialClinico1).isNotEqualTo(historialClinico2);
    }

    @Test
    void mascotaTest() {
        HistorialClinico historialClinico = getHistorialClinicoRandomSampleGenerator();
        Mascota mascotaBack = getMascotaRandomSampleGenerator();

        historialClinico.setMascota(mascotaBack);
        assertThat(historialClinico.getMascota()).isEqualTo(mascotaBack);

        historialClinico.mascota(null);
        assertThat(historialClinico.getMascota()).isNull();
    }

    @Test
    void consultaTest() {
        HistorialClinico historialClinico = getHistorialClinicoRandomSampleGenerator();
        Consulta consultaBack = getConsultaRandomSampleGenerator();

        historialClinico.addConsulta(consultaBack);
        assertThat(historialClinico.getConsultas()).containsOnly(consultaBack);
        assertThat(consultaBack.getHistorialClinico()).isEqualTo(historialClinico);

        historialClinico.removeConsulta(consultaBack);
        assertThat(historialClinico.getConsultas()).doesNotContain(consultaBack);
        assertThat(consultaBack.getHistorialClinico()).isNull();

        historialClinico.consultas(new HashSet<>(Set.of(consultaBack)));
        assertThat(historialClinico.getConsultas()).containsOnly(consultaBack);
        assertThat(consultaBack.getHistorialClinico()).isEqualTo(historialClinico);

        historialClinico.setConsultas(new HashSet<>());
        assertThat(historialClinico.getConsultas()).doesNotContain(consultaBack);
        assertThat(consultaBack.getHistorialClinico()).isNull();
    }
}
