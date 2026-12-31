package dev.gabriel.sistemabancario.domain.repository;

import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.model.Cpf;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findById(UUID id);
    Optional<Account> findByAccountNumber(String accountNumber);
    Optional<Account> findByHolderCpf(Cpf cpf);
    boolean existsByHolderCpf(Cpf cpf);
}
