package com.shreyashah.webflux.service;

import com.shreyashah.webflux.model.Account;
import com.shreyashah.webflux.repo.AccountRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Mono<Account> create(Account account) {
        return repo.save(account);
    }

    public Mono<Account> getById(String id) {
        return repo.findById(id);
    }
}