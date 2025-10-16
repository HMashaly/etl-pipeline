package com.etl_pipeline.entity.tracking;


import com.etl_pipeline.dto.ClickDto;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "clicks", catalog = "tracking")
public class Click {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clickId;

    private Integer affiliateId;
    private Integer campaignId;
    private String userIp;
    private String device;
    private String userAgent;
    private LocalDateTime clickedAt;

    public static Click fromDto(ClickDto dto) {
        Click click = new Click();
        click.setAffiliateId(dto.affiliateId());
        click.setCampaignId(dto.campaignId());
        click.setUserIp(dto.userIp());
        click.setDevice(dto.device());
        click.setUserAgent(dto.userAgent());
        click.setClickedAt(dto.clickedAt() != null ? dto.clickedAt() : LocalDateTime.now());
        return click;
    }
}
