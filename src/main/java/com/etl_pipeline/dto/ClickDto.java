package com.etl_pipeline.dto;

import com.etl_pipeline.entity.tracking.Click;

import java.time.LocalDateTime;

public record ClickDto(
        Long clickId,
        Integer affiliateId,
        Integer campaignId,
        String userIp,
        String device,
        String userAgent,
        LocalDateTime clickedAt
) {
    public static ClickDto toDto(Click click) {
        return new ClickDto(
                click.getClickId(),
                click.getAffiliateId(),
                click.getCampaignId(),
                click.getUserIp(),
                click.getDevice(),
                click.getUserAgent(),
                click.getClickedAt()
        );
    }
}
