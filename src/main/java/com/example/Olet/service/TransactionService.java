package com.example.Olet.service;

import com.example.Olet.dto.TransferRequest;
import com.example.Olet.model.Transaction;
import com.example.Olet.model.Wallet;
import com.example.Olet.repository.TransactionRepository;
import com.example.Olet.utils.Utils;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final WalletService walletService;

    public TransactionService(TransactionRepository transactionRepository, WalletService walletService) {
        this.transactionRepository = transactionRepository;
        this.walletService = walletService;
    }

    public Flux<Transaction> getAlltransactions(){
        return transactionRepository.findAll();
    }
    public Mono<Transaction>getByTransactionId(Long transactionId){
        return transactionRepository.findByTransactionId(transactionId);
    }
    public Flux<Transaction>getByWalletId(Long walletId){
        return transactionRepository.findByWalletId(walletId);
    }
    public Mono<Transaction>createTransaction(Transaction transaction){
        return transactionRepository.save(transaction);
    }
    public Mono<Void>DeleteTransaction(Transaction transaction){
        return transactionRepository.delete(transaction);
    }


    public Mono<Transaction> transfer(TransferRequest transferRequest) {
        // get wallet dulu
        Mono<Wallet> walletSender = walletService.findById(transferRequest.getSenderWalletId())
                .switchIfEmpty(Mono.defer(() -> Mono.error(new Exception("Sender Wallet Not Found"))));
        Mono<Wallet> walletRecipient = walletService.findById(transferRequest.getRecipientWalletId())
                .switchIfEmpty(Mono.defer(() -> Mono.error(new Exception("Recipient Wallet Not Found"))));

        return Mono.zip(walletSender, walletRecipient)
                .flatMap(tuple -> {
                    Wallet senderWallet = tuple.getT1();
                    Wallet recipientWallet = tuple.getT2();

                    Transaction txn = new Transaction();
                    txn.setTxnId("TXN-" + Utils.generateTransactionId());
                    txn.setAmount(new BigDecimal(transferRequest.getAmount()));
                    txn.setPaidAmount(new BigDecimal(transferRequest.getAmount()));
                    txn.setType("TRANSFER");
                    txn.setCreatedAt(LocalDateTime.now());
                    txn.setWalletId(senderWallet.getId());
                    txn.setRefId(recipientWallet.getId());
                    txn.setIdempotencyKey(UUID.randomUUID().toString());

                    // Check balance
                    if (!Utils.isBalanceEnough(senderWallet.getBalance(), transferRequest.getAmount())) {
                        txn.setStatus("FAILED");
                        txn.setDescription("Insufficient balance");

                        // Save only the transaction with FAILED status
                        return transactionRepository.save(txn);
                    }

                    // Otherwise, process as usual
                    senderWallet.setBalance(senderWallet.getBalance().subtract(transferRequest.getAmount()));
                    recipientWallet.setBalance(recipientWallet.getBalance().add(transferRequest.getAmount()));

                    txn.setStatus("SUCCESS");
                    txn.setDescription("Transfer completed successfully");

                    return walletService.save(senderWallet)
                            .then(walletService.save(recipientWallet))
                            .then(transactionRepository.save(txn));
                });
    }
}
