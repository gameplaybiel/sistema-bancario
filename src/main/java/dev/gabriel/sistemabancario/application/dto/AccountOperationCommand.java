package dev.gabriel.sistemabancario.application.dto;

import java.math.BigDecimal;

public record AccountOperationCommand(
        String accountNumber,
        BigDecimal amount
) {}
