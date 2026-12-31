package dev.gabriel.sistemabancario.domain.model;

import dev.gabriel.sistemabancario.domain.exception.DomainException;

public record Cpf(String value) {
    public Cpf {
        if (value == null || !value.matches("\\d{11}") || value.chars().distinct().count() == 1){
            throw new DomainException("CPF inválido. Precisa conter exatamente 11 dígitos númericos");
        }

        // Adicionar o cálculo de dígitos verificadores
        for (int t = 9; t < 11; t++){
            int sum = 0;
            for (int i = 0; i < t; i++){
                sum += (value.charAt(i) - '0') * (t + 1 - i);
            }
            int digit = (sum * 10) % 11;
            if (digit == 10) digit = 0;

            if (digit != (value.charAt(t) - '0')){
                throw new DomainException("CPF inválido.");
            }
        }
    }
}
