package org.example.bankaccountservice.web;

import jakarta.validation.Valid;
import java.util.List;
import org.example.bankaccountservice.dto.AccountDto;
import org.example.bankaccountservice.dto.AccountInput;
import org.example.bankaccountservice.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/bankAccounts", "/bankAccount"})
public class AccountRestController {
    private final AccountService accounts;

    public AccountRestController(AccountService accounts) {
        this.accounts = accounts;
    }

    @GetMapping
    public List<AccountDto> list() {
        return accounts.list();
    }

    @GetMapping("/{id}")
    public AccountDto get(@PathVariable String id) {
        return accounts.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountDto create(@Valid @RequestBody AccountInput input) {
        return accounts.create(input);
    }

    @PutMapping("/{id}")
    public AccountDto update(@PathVariable String id, @Valid @RequestBody AccountInput input) {
        return accounts.update(id, input);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        accounts.delete(id);
    }
}
