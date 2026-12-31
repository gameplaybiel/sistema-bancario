package dev.gabriel.sistemabancario;

import dev.gabriel.sistemabancario.application.dto.AccountOperationCommand;
import dev.gabriel.sistemabancario.application.dto.OpenAccountCommand;
import dev.gabriel.sistemabancario.application.dto.TransferMoneyCommand;
import dev.gabriel.sistemabancario.application.usecase.DepositUseCase;
import dev.gabriel.sistemabancario.application.usecase.OpenAccountUseCase;
import dev.gabriel.sistemabancario.application.usecase.TransferMoneyUseCase;
import dev.gabriel.sistemabancario.domain.exception.DomainException;
import dev.gabriel.sistemabancario.domain.model.Money;
import dev.gabriel.sistemabancario.domain.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class TransferMoneyUseCaseIntegrationTest {

    @Autowired
    private OpenAccountUseCase openAccountUseCase;

    @Autowired
    private DepositUseCase depositUseCase;

    @Autowired
    private TransferMoneyUseCase transferMoneyUseCase;

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void shouldTransferBalanceBetweenAccounts(){
        openAccountUseCase.execute(new OpenAccountCommand("1001", "Conta Origem", "12345678909"));
        openAccountUseCase.execute(new OpenAccountCommand("1002", "Conta Destino", "11144477735"));

        depositUseCase.execute(new AccountOperationCommand("1001",
                new BigDecimal("500.00")));

        transferMoneyUseCase.execute(new TransferMoneyCommand("1001",
                "1002", new BigDecimal("150.00")
        ));

        var source = accountRepository.findByAccountNumber("1001").orElseThrow();
        var target = accountRepository.findByAccountNumber("1002").orElseThrow();

        assertEquals(Money.of(new BigDecimal("350.00")), source.getBalance());
        assertEquals(Money.of(new BigDecimal("150.00")), target.getBalance());
    }

    @Test
    void shouldRollbackWhenTransferFailsDueToInsufficientBalance(){
        openAccountUseCase.execute(new OpenAccountCommand("2001", "Origem Sem Saldo", "12345678909"));
        openAccountUseCase.execute(new OpenAccountCommand("2002", "Destino", "52998224725"));

        depositUseCase.execute(new AccountOperationCommand("2001", new BigDecimal("100.00")));

        assertThrows(
                DomainException.class,
                () -> transferMoneyUseCase.execute(new TransferMoneyCommand(
                   "2001", "2002", new BigDecimal("250.00")
                )));

        var source = accountRepository.findByAccountNumber("2001").orElseThrow();
        var target = accountRepository.findByAccountNumber("2002").orElseThrow();

        assertEquals(Money.of(new BigDecimal("100.00")), source.getBalance());
        assertEquals(Money.of(new BigDecimal("0.00")), target.getBalance());
    }
}
