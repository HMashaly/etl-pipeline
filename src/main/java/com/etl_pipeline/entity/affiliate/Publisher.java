package com.etl_pipeline.entity.affiliate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "publisher", catalog = "affiliate")
@Data
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer affiliateId;

    private String name;
    private String email;
    private String website;
    private String status;
}
