package dev.gabriel.sistemabancario.application.usecase;

import dev.gabriel.sistemabancario.application.dto.AccountOperationCommand;
import dev.gabriel.sistemabancario.application.dto.AccountResponse;
import dev.gabriel.sistemabancario.application.exception.AccountNotFoundException;
import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.model.Money;
import dev.gabriel.sistemabancario.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepositUseCase {
    private final AccountRepository accountRepository;

    public DepositUseCase(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountResponse execute(AccountOperationCommand command) {
        Account account = accountRepository.findByAccountNumber(command.accountNumber())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Conta não encontrada: " + command.accountNumber()
                ));

        account.deposit(Money.of(command.amount()));
        Account saved = accountRepository.save(account);
        return AccountResponse.from(saved);
    }
}
