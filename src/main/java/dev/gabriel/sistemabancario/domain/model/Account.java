package dev.gabriel.sistemabancario.domain.model;

import dev.gabriel.sistemabancario.domain.exception.DomainException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class Account {
    private final UUID id;
    private final String accountNumber;
    private final String holderName;
    private final Cpf holderCpf;
    private Money balance;
    private final LocalDateTime createdAt;

    // Construtor para criar uma NOVA conta
    public Account (String accountNumber, String holderName, Cpf holderCpf) {
        if (holderName == null || holderName.isBlank()){
            throw new DomainException("O nome completo do titular é obrigatório.");
        }

        this.id = UUID.randomUUID();
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.holderCpf = holderCpf;
        this.balance = Money.ZERO;
        this.createdAt = LocalDateTime.now();
    }

    // Construtor para RECONSTRUIR uma conta vinda do banco de dados
    public Account (UUID id, String accountNumber, String holderName, Cpf holderCpf, Money balance, LocalDateTime createdAt) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.holderCpf = holderCpf;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    // Regras de negócios
    public void deposit(Money amount){
        if (amount == null || amount.isNegativeOrZero()){
            throw new DomainException("O valor do depósito precisa ser maior que 0.");
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(Money amount){
        if (amount == null || amount.isNegativeOrZero()){
            throw new DomainException("O valor do saque precisa ser maior do que zero.");
        }
        if(!this.balance.isGreaterThanOrEqualTo(amount)){
            throw new DomainException("Saldo insuficiente para efetuar o saque.");
        }
        this.balance = this.balance.subtract(amount);
    }
}
