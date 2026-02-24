//N01684878 shreyashah

package com.shreyashah.webflux.controller;

import com.shreyashah.webflux.model.Account;
import com.shreyashah.webflux.service.AccountService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Account> create(@RequestBody Account account) {
        return service.create(account);
    }

    @GetMapping("/{id}")
    public Mono<Account> getById(@PathVariable String id) {
        return service.getById(id);
    }
}