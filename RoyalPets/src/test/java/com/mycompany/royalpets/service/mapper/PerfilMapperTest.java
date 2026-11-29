package com.mycompany.royalpets.service.mapper;

import static com.mycompany.royalpets.domain.PerfilAsserts.*;
import static com.mycompany.royalpets.domain.PerfilTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PerfilMapperTest {

    private PerfilMapper perfilMapper;

    @BeforeEach
    void setUp() {
        perfilMapper = new PerfilMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPerfilSample1();
        var actual = perfilMapper.toEntity(perfilMapper.toDto(expected));
        assertPerfilAllPropertiesEquals(expected, actual);
    }
}
