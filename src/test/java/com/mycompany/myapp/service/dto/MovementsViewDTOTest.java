package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MovementsViewDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MovementsViewDTO.class);
        MovementsViewDTO movementsViewDTO1 = new MovementsViewDTO();
        movementsViewDTO1.setId(1L);
        MovementsViewDTO movementsViewDTO2 = new MovementsViewDTO();
        assertThat(movementsViewDTO1).isNotEqualTo(movementsViewDTO2);
        movementsViewDTO2.setId(movementsViewDTO1.getId());
        assertThat(movementsViewDTO1).isEqualTo(movementsViewDTO2);
        movementsViewDTO2.setId(2L);
        assertThat(movementsViewDTO1).isNotEqualTo(movementsViewDTO2);
        movementsViewDTO1.setId(null);
        assertThat(movementsViewDTO1).isNotEqualTo(movementsViewDTO2);
    }
}
