package com.etl_pipeline.entity.affiliate;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "affiliate_campaigns", catalog = "affiliate")
public class AffiliateCampaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer campaignId;

    private LocalDateTime assignedAt;

    private String status;

    @ManyToOne
    @JoinColumn(name = "affiliate_id")
    private Publisher publisher;
}
