package org.example.bankaccountservice.service;

import jakarta.validation.Valid;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.example.bankaccountservice.Entites.BankAccount;
import org.example.bankaccountservice.Repositories.BankAccountRepository;
import org.example.bankaccountservice.dto.AccountDto;
import org.example.bankaccountservice.dto.AccountInput;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

@Service
@Validated
public class AccountService {
    private final BankAccountRepository accounts;

    public AccountService(BankAccountRepository accounts) {
        this.accounts = accounts;
    }

    @Transactional(readOnly = true)
    public List<AccountDto> list() {
        return accounts.findAll().stream().map(AccountMapper::view).toList();
    }

    @Transactional(readOnly = true)
    public AccountDto get(String id) {
        return AccountMapper.view(find(id));
    }

    @Transactional
    public AccountDto create(@Valid AccountInput input) {
        BankAccount account = BankAccount.builder().id(UUID.randomUUID().toString()).createdAt(Instant.now()).build();
        AccountMapper.apply(input, account);
        return AccountMapper.view(accounts.save(account));
    }

    @Transactional
    public AccountDto update(String id, @Valid AccountInput input) {
        BankAccount account = find(id);
        AccountMapper.apply(input, account);
        return AccountMapper.view(account);
    }

    @Transactional
    public void delete(String id) {
        accounts.delete(find(id));
    }

    private BankAccount find(String id) {
        return accounts.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }
}
