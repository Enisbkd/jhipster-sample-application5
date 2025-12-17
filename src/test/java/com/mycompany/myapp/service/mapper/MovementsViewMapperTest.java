package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.MovementsViewAsserts.*;
import static com.mycompany.myapp.domain.MovementsViewTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MovementsViewMapperTest {

    private MovementsViewMapper movementsViewMapper;

    @BeforeEach
    void setUp() {
        movementsViewMapper = new MovementsViewMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMovementsViewSample1();
        var actual = movementsViewMapper.toEntity(movementsViewMapper.toDto(expected));
        assertMovementsViewAllPropertiesEquals(expected, actual);
    }
}
