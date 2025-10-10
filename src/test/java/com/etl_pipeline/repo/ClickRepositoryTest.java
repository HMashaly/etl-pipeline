package com.etl_pipeline.repo;

import com.etl_pipeline.entity.tracking.Click;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class ClickRepositoryTest {

    @Autowired
    private ClickRepository clickRepository;

    @Test
    void shouldSaveAndFindClick() {
        Click click = new Click();
        click.setAffiliateId(1);
        click.setCampaignId(2);
        click.setUserIp("127.0.0.1");
        click.setDevice("desktop");
        click.setUserAgent("JUnit");

        clickRepository.save(click);

        List<Click> all = clickRepository.findAll();
        assertThat(all).hasSize(1);
        assertThat(all.get(0).getAffiliateId()).isEqualTo(1);
        assertThat(all.get(0).getDevice()).isEqualTo("desktop");
    }

    @Test
    void shouldFindByAffiliateId() {
        Click c1 = new Click();
        c1.setAffiliateId(10);
        c1.setCampaignId(99);
        clickRepository.save(c1);

        List<Click> found = clickRepository.findByAffiliateId(10);
        assertThat(found).isNotEmpty();
        assertThat(found.get(0).getAffiliateId()).isEqualTo(10);
    }
}
