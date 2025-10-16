package com.etl_pipeline.repo;


import com.etl_pipeline.entity.merchant.MerchantCampaign;
import com.etl_pipeline.entity.merchant.MerchantProfile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class MerchantCampaignRepositoryTest {

    @Autowired
    private MerchantCampaignRepository campaignRepository;

    @Autowired
    private MerchantProfileRepository profileRepository;

    private MerchantProfile profile;

    @BeforeEach
    void setup() {
        // Create a sample merchant profile
        profile = new MerchantProfile();
        profile.setName("Test Merchant");
        profile.setContactEmail("test@merchant.com");
        profile.setWebsite("https://testmerchant.com");
        profile.setCountry("USA");
        profileRepository.save(profile);
    }

    @Test
    void shouldSaveAndFindCampaign() {
        MerchantCampaign campaign = new MerchantCampaign();
        campaign.setMerchantProfile(profile);
        campaign.setName("Autumn Sale");
        campaign.setPayoutType(MerchantCampaign.PayoutType.CPS);
        campaign.setPayoutValue(BigDecimal.valueOf(10.50));
        campaign.setStartDate(LocalDate.now().minusDays(3));
        campaign.setEndDate(LocalDate.now().plusDays(7));

        campaignRepository.save(campaign);

        List<MerchantCampaign> campaigns = campaignRepository.findAll();
        assertThat(campaigns).isNotEmpty();
        assertThat(campaigns.getFirst().getName()).isEqualTo("Autumn Sale");
    }

    @Test
    void shouldFindRecentCampaignsWithinLast7Days() {
        // Recent campaign (should be found)
        MerchantCampaign recent = new MerchantCampaign();
        recent.setMerchantProfile(profile);
        recent.setName("Recent Campaign");
        recent.setPayoutType(MerchantCampaign.PayoutType.CPA);
        recent.setPayoutValue(BigDecimal.valueOf(5.00));
        recent.setStartDate(LocalDate.now().minusDays(5));
        campaignRepository.save(recent);

        // Old campaign (should NOT be found)
        MerchantCampaign old = new MerchantCampaign();
        old.setMerchantProfile(profile);
        old.setName("Old Campaign");
        old.setPayoutType(MerchantCampaign.PayoutType.CPL);
        old.setPayoutValue(BigDecimal.valueOf(3.00));
        old.setStartDate(LocalDate.now().minusDays(15));
        campaignRepository.save(old);

        // Run the query
        List<MerchantCampaign> recentCampaigns = campaignRepository.findRecentCampaigns();

        assertThat(recentCampaigns)
                .extracting(MerchantCampaign::getName)
                .contains("Recent Campaign")
                .doesNotContain("Old Campaign");
    }
}