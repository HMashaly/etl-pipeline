package com.etl_pipeline.entity.merchant;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "merchant_profile", catalog = "merchant")
public class MerchantProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "merchant_id")
    private Integer id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "contact_email", unique = true, length = 150)
    private String contactEmail;

    @Column
    private String website;

    @Column(length = 100)
    private String country;

    @Column(name = "join_date", nullable = false)
    private LocalDateTime joinDate = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Status status = Status.active;

    @OneToMany(mappedBy = "merchantProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MerchantCampaign> campaigns;

    public enum Status {
        active, inactive
    }
}