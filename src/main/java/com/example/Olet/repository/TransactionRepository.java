package com.example.Olet.repository;

import com.example.Olet.model.Transaction;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface  TransactionRepository extends ReactiveCrudRepository<Transaction,Long>{
    Flux<Transaction> findByWalletId(Long walletId);
    Mono<Transaction> findByTransactionId(Long transactionId);
    Mono<Transaction>createTransaction(Mono<Transaction> transaction);
}