package com.etl_pipeline.repo;

import com.etl_pipeline.entity.merchant.MerchantCampaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MerchantCampaignRepository extends JpaRepository<MerchantCampaign, Integer> {

    @Query(
            value = "SELECT * FROM merchant.merchant_campaign " +
                    "WHERE start_date >= DATEADD('DAY', -7, CURRENT_DATE())",
            nativeQuery = true
    )
    List<MerchantCampaign> findRecentCampaigns();
}
