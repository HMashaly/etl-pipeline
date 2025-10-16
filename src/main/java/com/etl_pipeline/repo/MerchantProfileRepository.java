package com.etl_pipeline.repo;

import com.etl_pipeline.entity.merchant.MerchantProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantProfileRepository extends JpaRepository<MerchantProfile, Integer> {
}
