//N01684878 shreyashah

package com.shreyashah.webflux.controller;

import com.shreyashah.webflux.model.Savings;
import com.shreyashah.webflux.service.SavingsService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/savings")
public class SavingsController {

    private final SavingsService service;

    
    public SavingsController(SavingsService service) {
        this.service = service;
    }

    // CRUD 1: Create
    @PostMapping
    public Mono<Savings> create(@RequestBody Savings savings) {
        return service.create(savings);
    }

    // CRUD 2: Read by id
    @GetMapping("/{id}")
    public Mono<Savings> getById(@PathVariable String id) {
        return service.getById(id);
    }
}