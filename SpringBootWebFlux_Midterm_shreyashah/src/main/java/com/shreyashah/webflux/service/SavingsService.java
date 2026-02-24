package com.shreyashah.webflux.service;

import com.shreyashah.webflux.model.Savings;
import com.shreyashah.webflux.repo.SavingsRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class SavingsService {

    private final SavingsRepository repo;

  
    public SavingsService(SavingsRepository repo) {
        this.repo = repo;
    }

    public Mono<Savings> create(Savings savings) {
        return repo.save(savings);
    }

    public Mono<Savings> getById(String id) {
        return repo.findById(id);
    }
}