package com.example.Olet.dto;

import java.math.BigInteger;

public class TransferRequest{
    private Long senderWalletId;
    private Long recipientWalletId;
    private BigInteger amount;

    public BigInteger getAmount() {
        return amount;
    }

    public Long getSenderWalletId(){
        return senderWalletId;
    }
    public Long getRecipientWalletId(){
        return recipientWalletId;
    }
}
