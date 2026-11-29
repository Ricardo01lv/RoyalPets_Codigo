package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaServicioTestSamples.*;
import static com.mycompany.royalpets.domain.EmpleadoTestSamples.*;
import static com.mycompany.royalpets.domain.PerfilTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class EmpleadoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Empleado.class);
        Empleado empleado1 = getEmpleadoSample1();
        Empleado empleado2 = new Empleado();
        assertThat(empleado1).isNotEqualTo(empleado2);

        empleado2.setId(empleado1.getId());
        assertThat(empleado1).isEqualTo(empleado2);

        empleado2 = getEmpleadoSample2();
        assertThat(empleado1).isNotEqualTo(empleado2);
    }

    @Test
    void perfilTest() {
        Empleado empleado = getEmpleadoRandomSampleGenerator();
        Perfil perfilBack = getPerfilRandomSampleGenerator();

        empleado.setPerfil(perfilBack);
        assertThat(empleado.getPerfil()).isEqualTo(perfilBack);

        empleado.perfil(null);
        assertThat(empleado.getPerfil()).isNull();
    }

    @Test
    void citaServicioTest() {
        Empleado empleado = getEmpleadoRandomSampleGenerator();
        CitaServicio citaServicioBack = getCitaServicioRandomSampleGenerator();

        empleado.addCitaServicio(citaServicioBack);
        assertThat(empleado.getCitaServicios()).containsOnly(citaServicioBack);
        assertThat(citaServicioBack.getEmpleado()).isEqualTo(empleado);

        empleado.removeCitaServicio(citaServicioBack);
        assertThat(empleado.getCitaServicios()).doesNotContain(citaServicioBack);
        assertThat(citaServicioBack.getEmpleado()).isNull();

        empleado.citaServicios(new HashSet<>(Set.of(citaServicioBack)));
        assertThat(empleado.getCitaServicios()).containsOnly(citaServicioBack);
        assertThat(citaServicioBack.getEmpleado()).isEqualTo(empleado);

        empleado.setCitaServicios(new HashSet<>());
        assertThat(empleado.getCitaServicios()).doesNotContain(citaServicioBack);
        assertThat(citaServicioBack.getEmpleado()).isNull();
    }
}
