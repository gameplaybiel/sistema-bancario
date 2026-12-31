package dev.gabriel.sistemabancario.application.dto;

import dev.gabriel.sistemabancario.domain.model.Account;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        String accountNumber,
        String holderName,
        String holderCpf,
        BigDecimal balance,
        LocalDateTime createdAt
) {
    public static AccountResponse from(Account account){
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getHolderName(),
                account.getHolderCpf().value(),
                account.getBalance().amount(),
                account.getCreatedAt()
        );
    }
}
