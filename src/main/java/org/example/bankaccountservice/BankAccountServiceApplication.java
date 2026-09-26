package org.example.bankaccountservice;

import org.example.bankaccountservice.Entites.BankAccount;
import org.example.bankaccountservice.Repositories.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;

@SpringBootApplication
public class BankAccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankAccountServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start (BankAccountRepository bankAccountRepository) {
        return args -> {
            for (int i = 1; i <= 10; i++) {
                BankAccount bankAccount =BankAccount.builder()
                        .id(UUID.randomUUID().toString())
                        .balance(Math.random() * 10000)
                        .createdAt(new Date())
                        .currency(Math.random() > 0.5 ? "USD" : "EUR")
                        .type(Math.random() > 0.5 ? org.example.bankaccountservice.Enums.AccountType.CURRENT_ACCOUNT : org.example.bankaccountservice.Enums.AccountType.SAVINGS_ACCOUNT)
                        .build();
                bankAccountRepository.save(bankAccount);
            }
        };
    }
}
