package com.mycompany.royalpets.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.royalpets.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ServicioMascotaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ServicioMascotaDTO.class);
        ServicioMascotaDTO servicioMascotaDTO1 = new ServicioMascotaDTO();
        servicioMascotaDTO1.setId(1L);
        ServicioMascotaDTO servicioMascotaDTO2 = new ServicioMascotaDTO();
        assertThat(servicioMascotaDTO1).isNotEqualTo(servicioMascotaDTO2);
        servicioMascotaDTO2.setId(servicioMascotaDTO1.getId());
        assertThat(servicioMascotaDTO1).isEqualTo(servicioMascotaDTO2);
        servicioMascotaDTO2.setId(2L);
        assertThat(servicioMascotaDTO1).isNotEqualTo(servicioMascotaDTO2);
        servicioMascotaDTO1.setId(null);
        assertThat(servicioMascotaDTO1).isNotEqualTo(servicioMascotaDTO2);
    }
}
