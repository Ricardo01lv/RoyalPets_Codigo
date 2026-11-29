package com.mycompany.royalpets.service.mapper;

import static com.mycompany.royalpets.domain.CitaServicioAsserts.*;
import static com.mycompany.royalpets.domain.CitaServicioTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CitaServicioMapperTest {

    private CitaServicioMapper citaServicioMapper;

    @BeforeEach
    void setUp() {
        citaServicioMapper = new CitaServicioMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCitaServicioSample1();
        var actual = citaServicioMapper.toEntity(citaServicioMapper.toDto(expected));
        assertCitaServicioAllPropertiesEquals(expected, actual);
    }
}
