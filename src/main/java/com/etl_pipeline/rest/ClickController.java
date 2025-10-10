package com.etl_pipeline.rest;

import com.etl_pipeline.entity.tracking.Click;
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
    public List<Click> getAllClicks() {
        return clickService.getAllClicks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Click> getClick(@PathVariable Long id) {
        return clickService.getClickById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/affiliate/{affiliateId}")
    public List<Click> getClicksByAffiliate(@PathVariable Integer affiliateId) {
        return clickService.getClicksByAffiliate(affiliateId);
    }

    @GetMapping("/campaign/{campaignId}")
    public List<Click> getClicksByCampaign(@PathVariable Integer campaignId) {
        return clickService.getClicksByCampaign(campaignId);
    }

    @PostMapping
    public Click recordClick(@RequestBody Click click) {
        return clickService.recordClick(click);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClick(@PathVariable Long id) {
        clickService.deleteClick(id);
        return ResponseEntity.noContent().build();
    }
}