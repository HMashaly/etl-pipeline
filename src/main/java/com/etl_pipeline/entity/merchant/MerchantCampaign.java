package com.etl_pipeline.entity.merchant;

import com.etl_pipeline.dto.MerchantCampaignDto;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "merchant_campaign", catalog = "merchant")
public class MerchantCampaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "campaign_id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id", nullable = false)
    private MerchantProfile merchantProfile;

    @Column(nullable = false, length = 150)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "payout_type", length = 3, nullable = false)
    private PayoutType payoutType;

    @Column(name = "payout_value", nullable = false, precision = 10, scale = 2)
    private BigDecimal payoutValue;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Status status = Status.active;

    public enum PayoutType {CPS, CPL, CPA}

    public enum Status {active, paused, ended}

    public static MerchantCampaign fromDto(MerchantCampaignDto dto, MerchantProfile profile) {
        MerchantCampaign campaign = new MerchantCampaign();
        campaign.setId(dto.id());
        campaign.setName(dto.name());
        campaign.setPayoutType(PayoutType.valueOf(dto.payoutType()));
        campaign.setPayoutValue(dto.payoutValue());
        campaign.setStartDate(dto.startDate());
        campaign.setEndDate(dto.endDate());
        campaign.setStatus(Status.valueOf(dto.status()));
        campaign.setMerchantProfile(profile);
        return campaign;
    }
}
