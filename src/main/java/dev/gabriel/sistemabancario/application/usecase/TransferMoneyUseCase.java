package dev.gabriel.sistemabancario.application.usecase;

import dev.gabriel.sistemabancario.application.dto.TransferMoneyCommand;
import dev.gabriel.sistemabancario.application.exception.AccountNotFoundException;
import dev.gabriel.sistemabancario.domain.exception.DomainException;
import dev.gabriel.sistemabancario.domain.model.Account;
import dev.gabriel.sistemabancario.domain.model.Money;
import dev.gabriel.sistemabancario.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferMoneyUseCase {
    private final AccountRepository accountRepository;

    public TransferMoneyUseCase(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public void execute(TransferMoneyCommand command){
        if (command.sourceAccountNumber().equals(command.targetAccountNumber())){
            throw new DomainException("A conta de origem e a conta de destino precisam ser diferentes.");
        }

        Account source = accountRepository.findByAccountNumber(command.sourceAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("Conta de origem não encontrada: " +
                        command.sourceAccountNumber()));

        Account target = accountRepository.findByAccountNumber(command.targetAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("Conta de destino não encontrada: " +
                        command.targetAccountNumber()));

        Money amount = Money.of(command.amount());

        source.withdraw(amount);
        target.deposit(amount);

        accountRepository.save(source);
        accountRepository.save(target);
    }
}
