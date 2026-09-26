package org.example.bankaccountservice.web;

import org.example.bankaccountservice.Entites.BankAccount;
import org.example.bankaccountservice.Repositories.BankAccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AccountRestController {
    private BankAccountRepository bankAccountRepository;

    public AccountRestController(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @GetMapping("/bankAccount")
    public List<BankAccount> getAccounts() {
        return bankAccountRepository.findAll();
    }

    @GetMapping("/bankAccount/{id}")
    public BankAccount getAccount(@PathVariable String id) {
        return bankAccountRepository.findById(id).orElse(null);
    }

    @PostMapping("/bankAccounts")
    public BankAccount updateAccount( @RequestBody BankAccount bankAccount) {
        return bankAccountRepository.save(bankAccount);
    }

}
