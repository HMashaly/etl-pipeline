package com.etl_pipeline.service;


import com.etl_pipeline.dto.MerchantCampaignDto;
import com.etl_pipeline.entity.merchant.MerchantCampaign;
import com.etl_pipeline.entity.merchant.MerchantProfile;
import com.etl_pipeline.repo.MerchantCampaignRepository;
import com.etl_pipeline.repo.MerchantProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MerchantCampaignService {

    private final MerchantCampaignRepository repository;
    private final MerchantProfileRepository profileRepository;

    public MerchantCampaignService(MerchantCampaignRepository repository, MerchantProfileRepository profileRepository) {
        this.repository = repository;
        this.profileRepository = profileRepository;
    }

    public List<MerchantCampaignDto> getAllCampaigns() {
        return repository.findAll()
                .stream()
                .map(MerchantCampaignDto::toDto)
                .toList();
    }

    public List<MerchantCampaignDto> getRecentCampaigns() {
        return repository.findRecentCampaigns()
                .stream()
                .map(MerchantCampaignDto::toDto)
                .toList();
    }

    public MerchantCampaignDto findById(Integer id) {
        return repository.findById(id)
                .map(MerchantCampaignDto::toDto)
                .orElse(null);
    }

    public MerchantCampaignDto saveCampaign(MerchantCampaignDto campaignDto) {

        Integer merchantId = campaignDto.merchantId();
        MerchantProfile profile = profileRepository.findById(merchantId)
                .orElseThrow(() -> new IllegalArgumentException("MerchantProfile not found for ID: " + merchantId));
        MerchantCampaign savedCampaign = repository.save(MerchantCampaign.fromDto(campaignDto, profile));
        return MerchantCampaignDto.toDto(savedCampaign);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}

