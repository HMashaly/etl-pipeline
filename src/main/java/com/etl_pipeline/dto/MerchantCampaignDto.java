package com.etl_pipeline.dto;

import com.etl_pipeline.entity.merchant.MerchantCampaign;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MerchantCampaignDto(
        Integer id,
        String name,
        String payoutType,
        BigDecimal payoutValue,
        LocalDate startDate,
        LocalDate endDate,
        String status,
        Integer merchantId,
        String merchantName
) {
    public static MerchantCampaignDto toDto(MerchantCampaign entity) {
        if (entity == null) {
            return null;
        }
        return new MerchantCampaignDto(
                entity.getId(),
                entity.getName(),
                entity.getPayoutType() != null ? entity.getPayoutType().name() : null,
                entity.getPayoutValue(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getStatus() != null ? entity.getStatus().name() : null,
                entity.getMerchantProfile() != null ? entity.getMerchantProfile().getId() : null,
                entity.getMerchantProfile() != null ? entity.getMerchantProfile().getName() : null
        );
    }
}

