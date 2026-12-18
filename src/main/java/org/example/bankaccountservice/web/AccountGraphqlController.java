package org.example.bankaccountservice.web;

import java.util.List;
import org.example.bankaccountservice.dto.AccountDto;
import org.example.bankaccountservice.dto.AccountInput;
import org.example.bankaccountservice.service.AccountService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

@Controller
class AccountGraphqlController {
    private final AccountService accounts;

    AccountGraphqlController(AccountService accounts) {
        this.accounts = accounts;
    }

    @QueryMapping
    List<AccountDto> accounts() {
        return accounts.list();
    }

    @QueryMapping
    AccountDto account(@Argument String id) {
        return accounts.get(id);
    }

    @MutationMapping
    AccountDto createAccount(@Argument AccountInput input) {
        return accounts.create(input);
    }

    @MutationMapping
    AccountDto updateAccount(@Argument String id, @Argument AccountInput input) {
        return accounts.update(id, input);
    }

    @MutationMapping
    boolean deleteAccount(@Argument String id) {
        accounts.delete(id);
        return true;
    }
}
