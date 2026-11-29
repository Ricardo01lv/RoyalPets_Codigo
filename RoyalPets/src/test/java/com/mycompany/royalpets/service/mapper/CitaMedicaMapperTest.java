package com.mycompany.royalpets.service.mapper;

import static com.mycompany.royalpets.domain.CitaMedicaAsserts.*;
import static com.mycompany.royalpets.domain.CitaMedicaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CitaMedicaMapperTest {

    private CitaMedicaMapper citaMedicaMapper;

    @BeforeEach
    void setUp() {
        citaMedicaMapper = new CitaMedicaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCitaMedicaSample1();
        var actual = citaMedicaMapper.toEntity(citaMedicaMapper.toDto(expected));
        assertCitaMedicaAllPropertiesEquals(expected, actual);
    }
}
