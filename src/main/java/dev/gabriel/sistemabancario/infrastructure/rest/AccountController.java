package dev.gabriel.sistemabancario.infrastructure.rest;

import dev.gabriel.sistemabancario.application.dto.*;
import dev.gabriel.sistemabancario.application.usecase.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final OpenAccountUseCase openAccountUseCase;
    private final GetAccountUseCase getAccountUseCase;
    private final DepositUseCase depositUseCase;
    private final WithdrawUseCase withdrawUseCase;
    private final TransferMoneyUseCase transferMoneyUseCase;

    public AccountController(
            OpenAccountUseCase openAccountUseCase,
            GetAccountUseCase getAccountUseCase,
            DepositUseCase depositUseCase,
            WithdrawUseCase withdrawUseCase,
            TransferMoneyUseCase transferMoneyUseCase) {
        this.openAccountUseCase = openAccountUseCase;
        this.getAccountUseCase = getAccountUseCase;
        this.depositUseCase = depositUseCase;
        this.withdrawUseCase = withdrawUseCase;
        this.transferMoneyUseCase = transferMoneyUseCase;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> openAccount(@RequestBody OpenAccountCommand command){
        AccountResponse response = openAccountUseCase.execute(command);
        return ResponseEntity.status(CREATED).body(response);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber){
        return ResponseEntity.ok(getAccountUseCase.execute(accountNumber));
    }

    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<AccountResponse> deposit(
            @PathVariable String accountNumber,
            @RequestBody AmountRequest request
    ) {
        AccountResponse response = depositUseCase.execute(
                new AccountOperationCommand(accountNumber, request.amount()));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<AccountResponse> withdraw(
            @PathVariable String accountNumber,
            @RequestBody AmountRequest request
    ){
        AccountResponse response = withdrawUseCase.execute(
                new AccountOperationCommand(accountNumber, request.amount()));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{accountNumber}/transfer")
    public ResponseEntity<Void> transfer(
            @PathVariable String accountNumber,
            @RequestBody TransferRequest request
    ){
        transferMoneyUseCase.execute(
                new TransferMoneyCommand(
                        accountNumber,
                        request.targetAccountNumber(),
                        request.amount()
                )
        );
        return ResponseEntity.noContent().build();
    }
}
