package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaMedicaTestSamples.*;
import static com.mycompany.royalpets.domain.ConsultaTestSamples.*;
import static com.mycompany.royalpets.domain.HistorialClinicoTestSamples.*;
import static com.mycompany.royalpets.domain.TratamientoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ConsultaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Consulta.class);
        Consulta consulta1 = getConsultaSample1();
        Consulta consulta2 = new Consulta();
        assertThat(consulta1).isNotEqualTo(consulta2);

        consulta2.setId(consulta1.getId());
        assertThat(consulta1).isEqualTo(consulta2);

        consulta2 = getConsultaSample2();
        assertThat(consulta1).isNotEqualTo(consulta2);
    }

    @Test
    void citaMedicaTest() {
        Consulta consulta = getConsultaRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        consulta.setCitaMedica(citaMedicaBack);
        assertThat(consulta.getCitaMedica()).isEqualTo(citaMedicaBack);

        consulta.citaMedica(null);
        assertThat(consulta.getCitaMedica()).isNull();
    }

    @Test
    void tratamientoTest() {
        Consulta consulta = getConsultaRandomSampleGenerator();
        Tratamiento tratamientoBack = getTratamientoRandomSampleGenerator();

        consulta.addTratamiento(tratamientoBack);
        assertThat(consulta.getTratamientos()).containsOnly(tratamientoBack);
        assertThat(tratamientoBack.getConsulta()).isEqualTo(consulta);

        consulta.removeTratamiento(tratamientoBack);
        assertThat(consulta.getTratamientos()).doesNotContain(tratamientoBack);
        assertThat(tratamientoBack.getConsulta()).isNull();

        consulta.tratamientos(new HashSet<>(Set.of(tratamientoBack)));
        assertThat(consulta.getTratamientos()).containsOnly(tratamientoBack);
        assertThat(tratamientoBack.getConsulta()).isEqualTo(consulta);

        consulta.setTratamientos(new HashSet<>());
        assertThat(consulta.getTratamientos()).doesNotContain(tratamientoBack);
        assertThat(tratamientoBack.getConsulta()).isNull();
    }

    @Test
    void historialClinicoTest() {
        Consulta consulta = getConsultaRandomSampleGenerator();
        HistorialClinico historialClinicoBack = getHistorialClinicoRandomSampleGenerator();

        consulta.setHistorialClinico(historialClinicoBack);
        assertThat(consulta.getHistorialClinico()).isEqualTo(historialClinicoBack);

        consulta.historialClinico(null);
        assertThat(consulta.getHistorialClinico()).isNull();
    }
}
