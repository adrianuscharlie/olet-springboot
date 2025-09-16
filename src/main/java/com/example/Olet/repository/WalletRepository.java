package com.example.Olet.repository;


import com.example.Olet.model.Wallet;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface WalletRepository extends ReactiveCrudRepository<Wallet,Long> {
    Mono<Wallet> findByWalletId(Long walletId);
    Mono<Long>getWalletBalance(Long walletId);
    Flux<Wallet> getWalletByUserId(Long userId);
}
