package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MovementsViewTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MovementsViewTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MovementsView.class);
        MovementsView movementsView1 = getMovementsViewSample1();
        MovementsView movementsView2 = new MovementsView();
        assertThat(movementsView1).isNotEqualTo(movementsView2);

        movementsView2.setId(movementsView1.getId());
        assertThat(movementsView1).isEqualTo(movementsView2);

        movementsView2 = getMovementsViewSample2();
        assertThat(movementsView1).isNotEqualTo(movementsView2);
    }
}
