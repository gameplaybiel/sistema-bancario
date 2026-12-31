package dev.gabriel.sistemabancario.application.dto;

import java.math.BigDecimal;

public record TransferMoneyCommand(
        String sourceAccountNumber,
        String targetAccountNumber,
        BigDecimal amount
) {}
