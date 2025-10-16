package com.etl_pipeline.rest;

import com.etl_pipeline.dto.ClickDto;
import com.etl_pipeline.service.ClickService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clicks")
public class ClickController {

    private final ClickService clickService;

    public ClickController(ClickService clickService) {
        this.clickService = clickService;
    }

    @GetMapping
    public ResponseEntity<List<ClickDto>> getAllClicks() {
        return ResponseEntity.ok(clickService.getAllClicks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClickDto> getClick(@PathVariable Long id) {
        return clickService.getClickById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/affiliate/{affiliateId}")
    public ResponseEntity<List<ClickDto>> getClicksByAffiliate(@PathVariable Integer affiliateId) {
        return ResponseEntity.ok(clickService.getClicksByAffiliate(affiliateId));
    }

    @GetMapping("/campaign/{campaignId}")
    public ResponseEntity<List<ClickDto>> getClicksByCampaign(@PathVariable Integer campaignId) {
        return ResponseEntity.ok(clickService.getClicksByCampaign(campaignId));
    }

    @PostMapping
    public ResponseEntity<ClickDto> recordClick(@RequestBody ClickDto clickDto) {
        return ResponseEntity.ok(clickService.recordClick(clickDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClick(@PathVariable Long id) {
        clickService.deleteClick(id);
        return ResponseEntity.noContent().build();
    }
}