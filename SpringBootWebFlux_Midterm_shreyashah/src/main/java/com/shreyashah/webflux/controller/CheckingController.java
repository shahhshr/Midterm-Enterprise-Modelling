//N01684878 shreyashah

package com.shreyashah.webflux.controller;

import com.shreyashah.webflux.model.Checking;
import com.shreyashah.webflux.service.CheckingService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/checking")
public class CheckingController {

    private final CheckingService service;

 
    public CheckingController(CheckingService service) {
        this.service = service;
    }

    // CRUD 1: Create
    @PostMapping
    public Mono<Checking> create(@RequestBody Checking checking) {
        return service.create(checking);
    }

    // CRUD 2: Read by id
    @GetMapping("/{id}")
    public Mono<Checking> getById(@PathVariable String id) {
        return service.getById(id);
    }
}