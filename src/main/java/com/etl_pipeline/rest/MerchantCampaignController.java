package com.etl_pipeline.rest;

import com.etl_pipeline.dto.MerchantCampaignDto;
import com.etl_pipeline.service.MerchantCampaignService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchant-campaigns")
public class MerchantCampaignController {

    private final MerchantCampaignService service;

    public MerchantCampaignController(MerchantCampaignService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MerchantCampaignDto>> getAll() {
        return ResponseEntity.ok(service.getAllCampaigns());
    }

    @GetMapping("/recent")
    public ResponseEntity<List<MerchantCampaignDto>> getRecent() {
        return ResponseEntity.ok(service.getRecentCampaigns());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantCampaignDto> getById(@PathVariable Integer id) {
        MerchantCampaignDto dto = service.findById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<MerchantCampaignDto> save(@RequestBody MerchantCampaignDto campaign) {
        return ResponseEntity.ok(service.saveCampaign(campaign));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
