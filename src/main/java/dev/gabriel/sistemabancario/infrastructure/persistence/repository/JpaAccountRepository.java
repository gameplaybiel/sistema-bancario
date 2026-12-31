package dev.gabriel.sistemabancario.infrastructure.persistence.repository;

import dev.gabriel.sistemabancario.infrastructure.persistence.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaAccountRepository extends JpaRepository<AccountEntity, UUID> {
    Optional<AccountEntity> findByAccountNumber(String accountNumber);
    Optional<AccountEntity> findByHolderCpf(String holderCpf);
    boolean existsByHolderCpf(String holderCpf);
}
