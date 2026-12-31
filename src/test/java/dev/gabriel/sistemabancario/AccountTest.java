package dev.gabriel.sistemabancario;

import dev.gabriel.sistemabancario.domain.exception.DomainException;
import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.model.Cpf;
import dev.gabriel.sistemabancario.domain.model.Money;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {
    // Usar um CPF válido para testes
    private static final String VALID_CPF = "12345678909";

    @Test
    void shouldDepositAndWithdrawSuccessfully(){
        Account account = new Account("0001", "Gabriel", new Cpf(VALID_CPF));

        account.deposit(Money.of(new BigDecimal("200.00")));
        account.withdraw(Money.of(new BigDecimal("75.00")));

        assertEquals(new BigDecimal("125.00"), account.getBalance().amount());
    }

    @Test
    void shouldThrowExceptionWhenWithdrawExceedsBalance(){
        Account account = new Account("0001", "Gabriel", new Cpf(VALID_CPF));
        account.deposit(Money.of(new BigDecimal("50.00")));

        assertThrows(
                DomainException.class,
                () -> account.withdraw(Money.of(new BigDecimal("100.00")))
        );
    }

    @Test
    void shouldRejectInvalidCpf(){
        assertThrows(DomainException.class, () -> new Cpf("12345678900"));
    }

    @Test
    void shouldThrowExceptionWhenDepositIsZeroNegativeOrNull() {
        Account account = new Account("0001", "Gabriel", new Cpf(VALID_CPF));

        assertThrows(DomainException.class, () -> account.deposit(Money.ZERO));
        assertThrows(DomainException.class, () -> account.deposit(Money.of(new BigDecimal("-50.00"))));
        assertThrows(DomainException.class, () -> account.deposit(null));
        assertEquals(Money.ZERO, account.getBalance());
    }

    @Test
    void shouldThrowExceptionWhenWithdrawIsZeroNegativeOrNull() {
        Account account = new Account("0001", "Gabriel", new Cpf(VALID_CPF));
        account.deposit(Money.of(new BigDecimal("100.00")));

        assertThrows(DomainException.class, () -> account.withdraw(Money.ZERO));
        assertThrows(DomainException.class, () -> account.withdraw(Money.of(new BigDecimal("-25.00"))));
        assertThrows(DomainException.class, () -> account.withdraw(null));
        assertEquals(new BigDecimal("100.00"), account.getBalance().amount());
    }
}
