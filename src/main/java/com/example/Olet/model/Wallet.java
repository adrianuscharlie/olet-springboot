package com.example.Olet.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigInteger;

@Table("wallets")
public class Wallet {
    @Id
    private Long id;
    private Long userId;
    private BigInteger balance;
    private BigInteger pendingBalance;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public Long getUserId() {return userId;}
    public void setUserId(Long walletId) {this.userId = walletId;}
    public BigInteger getBalance() {return balance;}
    public void setBalance(BigInteger balance) {this.balance = balance;}
    public BigInteger getPendingBalance() {return pendingBalance;}
    public void setPendingBalance(BigInteger pendingBalance) {this.pendingBalance = pendingBalance;}
    public Wallet(){}
    public Wallet(Long userId){
        this.userId = userId;
        this.balance = BigInteger.ZERO;
        this.pendingBalance = BigInteger.ZERO;
    }
}
