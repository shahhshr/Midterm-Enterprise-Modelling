package com.shreyashah.webflux.service;

import com.shreyashah.webflux.model.Checking;
import com.shreyashah.webflux.repo.CheckingRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CheckingService {

    private final CheckingRepository repo;

    
    public CheckingService(CheckingRepository repo) {
        this.repo = repo;
    }

    // CRUD 1: Create
    public Mono<Checking> create(Checking checking) {
        return repo.save(checking);
    }

    // CRUD 2: Read by id
    public Mono<Checking> getById(String id) {
        return repo.findById(id);
    }
}