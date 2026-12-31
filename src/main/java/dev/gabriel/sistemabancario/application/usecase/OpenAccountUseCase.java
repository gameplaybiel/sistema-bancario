package dev.gabriel.sistemabancario.application.usecase;

import dev.gabriel.sistemabancario.application.dto.AccountResponse;
import dev.gabriel.sistemabancario.application.dto.OpenAccountCommand;
import dev.gabriel.sistemabancario.domain.exception.DomainException;
import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.model.Cpf;
import dev.gabriel.sistemabancario.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OpenAccountUseCase {
    private final AccountRepository accountRepository;

    public OpenAccountUseCase(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountResponse execute(OpenAccountCommand command){
        Cpf cpf = new Cpf(command.holderCpf());

        if (accountRepository.existsByHolderCpf(cpf)){
            throw new DomainException("Já existe CPF na conta cadastrada.");
        }

        Account account = new Account(
                command.accountNumber(),
                command.holderName(),
                cpf
        );

        Account saved = accountRepository.save(account);
        return AccountResponse.from(saved);
    }
}
