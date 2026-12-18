package org.example.bankaccountservice.service;

import org.example.bankaccountservice.Entites.BankAccount;
import org.example.bankaccountservice.dto.AccountDto;
import org.example.bankaccountservice.dto.AccountInput;

final class AccountMapper {
    private AccountMapper() {
    }

    static AccountDto view(BankAccount account) {
        return new AccountDto(account.getId(), account.getCreatedAt().toString(),
                account.getBalance(), account.getCurrency(), account.getType());
    }

    static void apply(AccountInput input, BankAccount account) {
        account.setBalance(input.balance());
        account.setCurrency(input.currency());
        account.setType(input.type());
    }
}
