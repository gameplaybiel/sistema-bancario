package dev.gabriel.sistemabancario.domain.model;

import dev.gabriel.sistemabancario.domain.exception.DomainException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {
    public static final Money ZERO = new Money(BigDecimal.ZERO);

    public Money {
        if (amount == null) {
            throw new DomainException("O valor monetário nunca deve ser nulo.");
        }
        // Padronizar sempre nas 2 casas decimais
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static Money of(BigDecimal amount) {
        return new Money(amount);
    }

    public Money add(Money money){
        return new Money(amount.add(money.amount));
    }

    public Money subtract(Money money){
        return new Money(amount.subtract(money.amount));
    }

    public boolean isGreaterThanOrEqualTo(Money other){
        return this.amount.compareTo(other.amount) >= 0;
    }

    public boolean isNegativeOrZero(){
        return this.amount.compareTo(BigDecimal.ZERO) <= 0;
    }
}
