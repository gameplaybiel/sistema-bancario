package dev.gabriel.sistemabancario.application.dto;

import java.math.BigDecimal;

public record TransferRequest(String targetAccountNumber, BigDecimal amount){}
