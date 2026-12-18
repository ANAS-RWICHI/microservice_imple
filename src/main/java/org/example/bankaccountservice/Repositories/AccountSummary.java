package org.example.bankaccountservice.Repositories;

import java.math.BigDecimal;
import org.example.bankaccountservice.Entites.BankAccount;
import org.example.bankaccountservice.Enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "summary", types = BankAccount.class)
public interface AccountSummary {
    String getId();
    BigDecimal getBalance();
    String getCurrency();
    AccountType getType();
}
