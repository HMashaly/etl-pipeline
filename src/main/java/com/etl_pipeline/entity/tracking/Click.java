package com.etl_pipeline.entity.tracking;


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
}
