package com.etl_pipeline.service;

import com.etl_pipeline.dto.ClickDto;
import com.etl_pipeline.entity.tracking.Click;
import com.etl_pipeline.repo.ClickRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class ClickServiceTest {

    private ClickRepository clickRepository;
    private ClickService clickService;

    @BeforeEach
    void setup() {
        clickRepository = Mockito.mock(ClickRepository.class);
        clickService = new ClickService(clickRepository);
    }

    @Test
    void shouldReturnClicksByAffiliateId() {
        Click c = new Click();
        c.setAffiliateId(1);

        when(clickRepository.findByAffiliateId(1)).thenReturn(List.of(c));

        List<ClickDto> result = clickService.getClicksByAffiliate(1);

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().affiliateId()).isEqualTo(1);
    }

}
