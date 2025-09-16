package com.example.Olet.service;


import com.example.Olet.model.Wallet;
import com.example.Olet.repository.WalletRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigInteger;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }


    public Mono<Wallet> save(Wallet wallet){
        return walletRepository.save(wallet);
    }

    public Mono<Wallet>createWallet(Long userId){
        return walletRepository.save(new Wallet(userId))
                .doOnError(throwable ->
                        Mono.error(new Exception("Wallet Save Error")));
    }

    public Mono<Wallet>updateBalance(Long walletId,Double balance){
        return walletRepository.findByWalletId(walletId)
                .flatMap(wallet->{
                    BigInteger newBalance=BigInteger.valueOf(balance.longValue());
                    wallet.setBalance(newBalance);
                    return walletRepository.save(wallet);
                })
                .switchIfEmpty(Mono.error(new Exception("Wallet not found!")));
    }

    public Flux<Wallet> findByUserId(Long userId){
        return walletRepository.getWalletByUserId(userId)
                .switchIfEmpty(Mono.error(new Exception("Wallet not found!")));
    }
    public Mono<Wallet> findById(Long id){
        return walletRepository.findById(id);
    }

}
