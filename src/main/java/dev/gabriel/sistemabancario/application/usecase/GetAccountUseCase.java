package dev.gabriel.sistemabancario.application.usecase;

import dev.gabriel.sistemabancario.application.dto.AccountResponse;
import dev.gabriel.sistemabancario.application.exception.AccountNotFoundException;
import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetAccountUseCase {
    private final AccountRepository accountRepository;

    public GetAccountUseCase(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public AccountResponse execute(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Conta não encontrada: " + accountNumber
                ));

        return AccountResponse.from(account);
    }
}
