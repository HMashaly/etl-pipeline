package com.etl_pipeline.service;

import com.etl_pipeline.dto.ClickDto;
import com.etl_pipeline.entity.tracking.Click;
import com.etl_pipeline.repo.ClickRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClickService {

    private final ClickRepository clickRepository;

    public ClickService(ClickRepository clickRepository) {
        this.clickRepository = clickRepository;
    }

    public List<ClickDto> getAllClicks() {
        return clickRepository.findAll()
                .stream()
                .map(ClickDto::toDto)
                .toList();
    }

    public Optional<ClickDto> getClickById(Long id) {
        return clickRepository.findById(id)
                .map(ClickDto::toDto);
    }

    public List<ClickDto> getClicksByAffiliate(Integer affiliateId) {
        return clickRepository.findByAffiliateId(affiliateId)
                .stream()
                .map(ClickDto::toDto)
                .toList();
    }

    public List<ClickDto> getClicksByCampaign(Integer campaignId) {
        return clickRepository.findByCampaignId(campaignId)
                .stream()
                .map(ClickDto::toDto)
                .toList();
    }

    public ClickDto recordClick(ClickDto clickDto) {
        Click saved = clickRepository.save(Click.fromDto(clickDto));
        return ClickDto.toDto(saved);
    }

    public void deleteClick(Long id) {
        clickRepository.deleteById(id);
    }
}
