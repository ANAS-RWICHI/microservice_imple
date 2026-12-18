package org.example.bankaccountservice.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.example.bankaccountservice.Enums.AccountType;

public record AccountInput(
        @NotNull @PositiveOrZero @Digits(integer = 12, fraction = 2) BigDecimal balance,
        @NotNull @Pattern(regexp = "[A-Z]{3}") String currency,
        @NotNull AccountType type
) {
}
