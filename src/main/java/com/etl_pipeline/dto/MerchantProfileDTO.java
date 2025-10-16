package com.etl_pipeline.dto;

import com.etl_pipeline.entity.merchant.MerchantProfile;

import java.time.LocalDateTime;

public record MerchantProfileDTO(
        Integer id,
        String name,
        String contactEmail,
        String website,
        String country,
        LocalDateTime joinDate,
        String status
) {

    public static MerchantProfileDTO fromEntity(MerchantProfile profile) {
        return new MerchantProfileDTO(
                profile.getId(),
                profile.getName(),
                profile.getContactEmail(),
                profile.getWebsite(),
                profile.getCountry(),
                profile.getJoinDate(),
                profile.getStatus().name()
        );
    }

    public static MerchantProfile toEntity(MerchantProfileDTO dto) {
        MerchantProfile profile = new MerchantProfile();
        profile.setId(dto.id());
        profile.setName(dto.name());
        profile.setContactEmail(dto.contactEmail());
        profile.setWebsite(dto.website());
        profile.setCountry(dto.country());
        profile.setJoinDate(dto.joinDate());
        profile.setStatus(MerchantProfile.Status.valueOf(dto.status()));
        return profile;
    }
}
