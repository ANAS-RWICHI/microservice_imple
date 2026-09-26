package org.example.bankaccountservice.Repositories;

import org.example.bankaccountservice.Entites.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
}
