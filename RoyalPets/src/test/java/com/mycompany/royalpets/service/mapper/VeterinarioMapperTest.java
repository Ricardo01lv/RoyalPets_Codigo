package com.mycompany.royalpets.service.mapper;

import static com.mycompany.royalpets.domain.VeterinarioAsserts.*;
import static com.mycompany.royalpets.domain.VeterinarioTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VeterinarioMapperTest {

    private VeterinarioMapper veterinarioMapper;

    @BeforeEach
    void setUp() {
        veterinarioMapper = new VeterinarioMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getVeterinarioSample1();
        var actual = veterinarioMapper.toEntity(veterinarioMapper.toDto(expected));
        assertVeterinarioAllPropertiesEquals(expected, actual);
    }
}
