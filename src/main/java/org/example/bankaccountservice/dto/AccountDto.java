package org.example.bankaccountservice.dto;

import java.math.BigDecimal;
import org.example.bankaccountservice.Enums.AccountType;

public record AccountDto(String id, String createdAt, BigDecimal balance, String currency, AccountType type) {
}
