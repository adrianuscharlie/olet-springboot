package com.example.Olet.controller;


import com.example.Olet.dto.BaseResponse;
import com.example.Olet.dto.ErrorResponse;
import com.example.Olet.dto.SuccessResponse;
import com.example.Olet.dto.TransferRequest;
import com.example.Olet.model.Transaction;
import com.example.Olet.service.TransactionService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public Flux<Transaction> getAll() {
        return transactionService.getAlltransactions();
    }

    @GetMapping("/{id}")
    public Mono<Transaction> getById(@PathVariable Long id) {
        return transactionService.getByTransactionId(id);
    }

    @GetMapping("/wallet/{walletId}")
    public Flux<Transaction> getByWallet(@PathVariable Long walletId) {
        return transactionService.getByWalletId(walletId);
    }
    @PostMapping
    public Mono<Transaction> save(@RequestBody Transaction transaction) {
        return transactionService.createTransaction(transaction);
    }
    @DeleteMapping
    public Mono<Void> delete(@RequestBody Transaction transaction) {
        return transactionService.DeleteTransaction(transaction);
    }

    @PostMapping("/transfer")
    public Mono<BaseResponse<?>> transfer(@RequestBody TransferRequest transferRequest) {
        return transactionService.transfer(transferRequest)
                .map(txn -> {
                    if ("SUCCESS".equals(txn.getStatus())) {
                        return new SuccessResponse<>(txn);
                    } else {
                        return new ErrorResponse("99", txn.getDescription());
                    }
                })
                .onErrorResume(e ->
                        Mono.just(new ErrorResponse("99", e.getMessage()))
                );
    }

}
