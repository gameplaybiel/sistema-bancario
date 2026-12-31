package dev.gabriel.sistemabancario.application.dto;

public record OpenAccountCommand(
        String accountNumber,
        String holderName,
        String holderCpf
) {}
