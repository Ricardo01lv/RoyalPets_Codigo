package com.mycompany.royalpets.domain;

import static com.mycompany.royalpets.domain.CitaMedicaTestSamples.*;
import static com.mycompany.royalpets.domain.PerfilTestSamples.*;
import static com.mycompany.royalpets.domain.VeterinarioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class VeterinarioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Veterinario.class);
        Veterinario veterinario1 = getVeterinarioSample1();
        Veterinario veterinario2 = new Veterinario();
        assertThat(veterinario1).isNotEqualTo(veterinario2);

        veterinario2.setId(veterinario1.getId());
        assertThat(veterinario1).isEqualTo(veterinario2);

        veterinario2 = getVeterinarioSample2();
        assertThat(veterinario1).isNotEqualTo(veterinario2);
    }

    @Test
    void perfilTest() {
        Veterinario veterinario = getVeterinarioRandomSampleGenerator();
        Perfil perfilBack = getPerfilRandomSampleGenerator();

        veterinario.setPerfil(perfilBack);
        assertThat(veterinario.getPerfil()).isEqualTo(perfilBack);

        veterinario.perfil(null);
        assertThat(veterinario.getPerfil()).isNull();
    }

    @Test
    void citaMedicaTest() {
        Veterinario veterinario = getVeterinarioRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        veterinario.addCitaMedica(citaMedicaBack);
        assertThat(veterinario.getCitaMedicas()).containsOnly(citaMedicaBack);
        assertThat(citaMedicaBack.getVeterinario()).isEqualTo(veterinario);

        veterinario.removeCitaMedica(citaMedicaBack);
        assertThat(veterinario.getCitaMedicas()).doesNotContain(citaMedicaBack);
        assertThat(citaMedicaBack.getVeterinario()).isNull();

        veterinario.citaMedicas(new HashSet<>(Set.of(citaMedicaBack)));
        assertThat(veterinario.getCitaMedicas()).containsOnly(citaMedicaBack);
        assertThat(citaMedicaBack.getVeterinario()).isEqualTo(veterinario);

        veterinario.setCitaMedicas(new HashSet<>());
        assertThat(veterinario.getCitaMedicas()).doesNotContain(citaMedicaBack);
        assertThat(citaMedicaBack.getVeterinario()).isNull();
    }
}
