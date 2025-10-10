package com.etl_pipeline.service;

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

    public List<Click> getAllClicks() {
        return clickRepository.findAll();
    }

    public Optional<Click> getClickById(Long id) {
        return clickRepository.findById(id);
    }

    public List<Click> getClicksByAffiliate(Integer affiliateId) {
        return clickRepository.findByAffiliateId(affiliateId);
    }

    public List<Click> getClicksByCampaign(Integer campaignId) {
        return clickRepository.findByCampaignId(campaignId);
    }

    public Click recordClick(Click click) {
        return clickRepository.save(click);
    }

    public void deleteClick(Long id) {
        clickRepository.deleteById(id);
    }
}
