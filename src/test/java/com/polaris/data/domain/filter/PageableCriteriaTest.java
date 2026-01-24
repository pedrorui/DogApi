package com.polaris.data.domain.filter;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class PageableCriteriaTest {
    @Test
    void pageableCriteriaInvalidPageReturnsZeroSuccess() {
        PageableCriteria pageableCriteria = new PageableCriteria(-2, 10);

        assertThat(pageableCriteria.getPageOffset()).isEqualTo(0);
        assertThat(pageableCriteria.getPageLimit()).isEqualTo(10);
    }
}
