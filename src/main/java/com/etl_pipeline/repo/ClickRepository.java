package com.etl_pipeline.repo;

import com.etl_pipeline.entity.tracking.Click;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClickRepository extends JpaRepository<Click, Long> {
    List<Click> findByAffiliateId(Integer affiliateId);
    List<Click> findByCampaignId(Integer campaignId);
}

