package com.etl_pipeline.rest;


import com.etl_pipeline.entity.affiliate.Publisher;
import com.etl_pipeline.service.PublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
public class PublisherController {
    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public List<Publisher> list() {
        return publisherService.getAllPublishers();
    }

    @GetMapping("/{id}")
    public Publisher get(@PathVariable Integer id) {
        return publisherService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Publisher> create(@RequestBody Publisher pub) {
        Publisher created = publisherService.createPublisher(pub);
        return ResponseEntity.ok(created);
    }

//    @PutMapping("/{id}")
//    public Publisher update(@PathVariable Integer id, @RequestBody Publisher pub) {
//        return publisherService.updatePublisher(id, pub);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }
}
