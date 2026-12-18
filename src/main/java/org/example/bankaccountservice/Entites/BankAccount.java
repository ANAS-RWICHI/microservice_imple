package org.example.bankaccountservice.Entites;

import jakarta.persistence.*;
import lombok.*;
import org.example.bankaccountservice.Enums.AccountType;
import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class BankAccount {
    @Id
    private String id;
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal balance;
    @Column(nullable = false, length = 3)
    private String currency;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType type;
}
