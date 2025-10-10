package com.etl_pipeline.service;

import java.util.List;

import com.etl_pipeline.entity.affiliate.Publisher;
import com.etl_pipeline.repo.PublisherRepository;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;


@Service
public class PublisherService {
    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public Publisher createPublisher(Publisher pub) {
        return publisherRepository.save(pub);
    }

    public List<Publisher> getAllPublishers() {
        return publisherRepository.findAll();
    }

    public Publisher getById(Integer id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publisher not found: " + id));
    }

//    @Transactional
//    public Publisher updatePublisher(Integer id, Publisher updated) {
//        Publisher existing = getById(id);
//        if (updated.getName() != null) existing.setName(updated.getName());
//        if (updated.getEmail() != null) existing.setEmail(updated.getEmail());
//        if (updated.getWebsite() != null) existing.setWebsite(updated.getWebsite());
//        if (updated.getStatus() != null) existing.setStatus(updated.getStatus());
//        return publisherRepository.save(existing);
//    }

    public void deletePublisher(Integer id) {
        publisherRepository.deleteById(id);
    }
}