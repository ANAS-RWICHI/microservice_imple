package org.example.bankaccountservice;

import java.math.BigDecimal;
import org.example.bankaccountservice.Enums.AccountType;
import org.example.bankaccountservice.dto.AccountInput;
import org.example.bankaccountservice.service.AccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BankAccountServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankAccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedDemoAccounts(AccountService accounts) {
        return args -> {
            if (accounts.list().isEmpty()) {
                accounts.create(new AccountInput(new BigDecimal("2500.50"), "MAD", AccountType.CURRENT_ACCOUNT));
                accounts.create(new AccountInput(new BigDecimal("7250.00"), "MAD", AccountType.SAVINGS_ACCOUNT));
            }
        };
    }
}
