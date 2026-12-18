package org.example.bankaccountservice.Repositories;

import org.example.bankaccountservice.Entites.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "accounts", collectionResourceRel = "accounts", excerptProjection = AccountSummary.class)
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
}
