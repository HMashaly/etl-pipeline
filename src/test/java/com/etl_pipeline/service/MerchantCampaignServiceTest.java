package com.etl_pipeline.service;


import com.etl_pipeline.dto.MerchantCampaignDto;
import com.etl_pipeline.entity.merchant.MerchantCampaign;
import com.etl_pipeline.entity.merchant.MerchantProfile;
import com.etl_pipeline.repo.MerchantCampaignRepository;
import com.etl_pipeline.repo.MerchantProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MerchantCampaignServiceTest {

    @Mock
    private MerchantCampaignRepository campaignRepository;

    @Mock
    private MerchantProfileRepository profileRepository;

    @InjectMocks
    private MerchantCampaignService campaignService;

    private MerchantProfile merchantProfile;
    private MerchantCampaign campaign;

    @BeforeEach
    void setUp() {
        // not needed after junit 5, instead @ExtendWith(MockitoExtension.class)
        //        MockitoAnnotations.openMocks(this);
//
        merchantProfile = new MerchantProfile();
        merchantProfile.setId(1);
        merchantProfile.setName("Test Merchant");

        campaign = new MerchantCampaign();
        campaign.setId(10);
        campaign.setName("Test Campaign");
        campaign.setPayoutType(MerchantCampaign.PayoutType.CPA);
        campaign.setPayoutValue(BigDecimal.valueOf(50.0));
        campaign.setStartDate(LocalDate.now());
        campaign.setMerchantProfile(merchantProfile);
    }

    @Test
    void shouldReturnAllCampaigns() {
        when(campaignRepository.findAll()).thenReturn(List.of(campaign));

        var result = campaignService.getAllCampaigns();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().name()).isEqualTo("Test Campaign");
        verify(campaignRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnRecentCampaigns() {
        when(campaignRepository.findRecentCampaigns()).thenReturn(List.of(campaign));

        var result = campaignService.getRecentCampaigns();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().payoutValue()).isEqualTo(BigDecimal.valueOf(50.0));
        verify(campaignRepository).findRecentCampaigns();
    }

    @Test
    void shouldFindById() {
        when(campaignRepository.findById(10)).thenReturn(Optional.of(campaign));

        var result = campaignService.findById(10);

        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(10);
        assertThat(result.name()).isEqualTo("Test Campaign");
    }

    @Test
    void shouldReturnNullWhenNotFoundById() {
        when(campaignRepository.findById(99)).thenReturn(Optional.empty());

        var result = campaignService.findById(99);

        assertThat(result).isNull();
    }

    @Test
    void shouldSaveCampaignSuccessfully() {
        // given
        MerchantCampaignDto dto = new MerchantCampaignDto(
                null,                        // id (new campaign)
                "New Campaign",              // name
                "CPA",                       // payoutType (must match enum name exactly)
                BigDecimal.valueOf(75.0),    // payoutValue
                LocalDate.now(),             // startDate
                LocalDate.now().plusDays(30),// endDate
                "active",                    // status (must match enum name exactly)
                1,                           // merchantId
                "Test Merchant"              // merchantName
        );

        when(profileRepository.findById(1)).thenReturn(Optional.of(merchantProfile));
        when(campaignRepository.save(any(MerchantCampaign.class))).thenReturn(campaign);

        // when
        var result = campaignService.saveCampaign(dto);

        // then
        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo("Test Campaign");
        verify(profileRepository).findById(1);
        verify(campaignRepository).save(any(MerchantCampaign.class));
    }

    @Test
    void shouldThrowWhenMerchantProfileNotFound() {
        MerchantCampaign.PayoutType payoutType = MerchantCampaign.PayoutType.valueOf("CPA");

        MerchantCampaignDto dto = new MerchantCampaignDto(
                null,                        // id
                "Invalid Campaign",           // name
                "Description here",           // description
                BigDecimal.valueOf(10),       // payout
                LocalDate.now(),              // startDate
                null,                         // endDate
                payoutType.name(),                        // payoutType as String
                999,                          // profileId
                "active"                      // status as String
        );

        when(profileRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> campaignService.saveCampaign(dto));
        verify(campaignRepository, never()).save(any());
    }

    @Test
    void shouldDeleteById() {
        doNothing().when(campaignRepository).deleteById(10);

        campaignService.deleteById(10);

        verify(campaignRepository).deleteById(10);
    }
}
