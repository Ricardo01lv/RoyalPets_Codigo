package com.mycompany.royalpets.service.mapper;

import static com.mycompany.royalpets.domain.MascotaAsserts.*;
import static com.mycompany.royalpets.domain.MascotaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MascotaMapperTest {

    private MascotaMapper mascotaMapper;

    @BeforeEach
    void setUp() {
        mascotaMapper = new MascotaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMascotaSample1();
        var actual = mascotaMapper.toEntity(mascotaMapper.toDto(expected));
        assertMascotaAllPropertiesEquals(expected, actual);
    }
}
