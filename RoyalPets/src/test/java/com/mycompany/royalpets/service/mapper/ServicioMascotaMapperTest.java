package com.mycompany.royalpets.service.mapper;

import static com.mycompany.royalpets.domain.ServicioMascotaAsserts.*;
import static com.mycompany.royalpets.domain.ServicioMascotaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ServicioMascotaMapperTest {

    private ServicioMascotaMapper servicioMascotaMapper;

    @BeforeEach
    void setUp() {
        servicioMascotaMapper = new ServicioMascotaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getServicioMascotaSample1();
        var actual = servicioMascotaMapper.toEntity(servicioMascotaMapper.toDto(expected));
        assertServicioMascotaAllPropertiesEquals(expected, actual);
    }
}
