package dev.gabriel.sistemabancario.infrastructure.persistence;

import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.model.Cpf;
import dev.gabriel.sistemabancario.domain.model.Money;
import dev.gabriel.sistemabancario.domain.repository.AccountRepository;
import dev.gabriel.sistemabancario.infrastructure.persistence.entity.AccountEntity;
import dev.gabriel.sistemabancario.infrastructure.persistence.repository.JpaAccountRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class AccountRepositoryImpl implements AccountRepository {
    private final JpaAccountRepository jpaAccountRepository;

    public AccountRepositoryImpl(JpaAccountRepository accountRepository) {
        this.jpaAccountRepository = accountRepository;
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = toEntity(account);
        AccountEntity saved = jpaAccountRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Account> findById(UUID id) {
        return jpaAccountRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return jpaAccountRepository.findByAccountNumber(accountNumber).map(this::toDomain);
    }

    @Override
    public Optional<Account> findByHolderCpf(Cpf cpf) {
        return jpaAccountRepository.findByHolderCpf(cpf.value()).map(this::toDomain);
    }

    @Override
    public boolean existsByHolderCpf(Cpf cpf) {
        return jpaAccountRepository.existsByHolderCpf(cpf.value());
    }

    private AccountEntity toEntity(Account account){
        return AccountEntity.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .holderName(account.getHolderName())
                .holderCpf(account.getHolderCpf().value())
                .balance(account.getBalance().amount())
                .createdAt(account.getCreatedAt())
                .build();
    }

    private Account toDomain(AccountEntity entity){
        return new Account(
                entity.getId(),
                entity.getAccountNumber(),
                entity.getHolderName(),
                new Cpf(entity.getHolderCpf()),
                Money.of(entity.getBalance()),
                entity.getCreatedAt()
        );
    }
}
