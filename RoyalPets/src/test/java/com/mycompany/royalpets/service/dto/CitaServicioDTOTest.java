package com.mycompany.royalpets.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CitaServicioDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CitaServicioDTO.class);
        CitaServicioDTO citaServicioDTO1 = new CitaServicioDTO();
        citaServicioDTO1.setId(1L);
        CitaServicioDTO citaServicioDTO2 = new CitaServicioDTO();
        assertThat(citaServicioDTO1).isNotEqualTo(citaServicioDTO2);
        citaServicioDTO2.setId(citaServicioDTO1.getId());
        assertThat(citaServicioDTO1).isEqualTo(citaServicioDTO2);
        citaServicioDTO2.setId(2L);
        assertThat(citaServicioDTO1).isNotEqualTo(citaServicioDTO2);
        citaServicioDTO1.setId(null);
        assertThat(citaServicioDTO1).isNotEqualTo(citaServicioDTO2);
    }
}
