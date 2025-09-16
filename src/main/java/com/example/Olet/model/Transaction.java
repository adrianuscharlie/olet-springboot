package com.example.Olet.model;


import com.example.Olet.utils.Utils;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("transactions")
public class Transaction {
    @Id
    private Long id;
    private String txnId;
    private Long walletId;
    private Long refId;
    private String status; // SUCCESS, FAILED, PENDING
    private BigDecimal amount;
    private BigDecimal paidAmount;
    private String type; // WITHDRAW, TOPUP, PAYMENT, TRANSFER, BILL
    private String description;
    private String idempotencyKey;
    private Long promoId;
    private LocalDateTime createdAt;
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTxnId() { return txnId; }
    public void setTxnId(String txnId) { this.txnId = txnId; }

    public Long getWalletId() { return walletId; }
    public void setWalletId(Long walletId) { this.walletId = walletId; }

    public Long getRefId() { return refId; }
    public void setRefId(Long refId) { this.refId = refId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getPaidAmount() { return paidAmount; }
    public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount = paidAmount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIdempotencyKey() { return idempotencyKey; }
    public void setIdempotencyKey(String idempotencyKey) { this.idempotencyKey = idempotencyKey; }

    public Long getPromoId() { return promoId; }
    public void setPromoId(Long promoId) { this.promoId = promoId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Transaction(Long id, String txnId, BigDecimal amount, String type, LocalDateTime createdAt, long walletId) {
        this.id = id;
        this.txnId = txnId;
        this.amount = amount;
        this.type = type;
        this.createdAt = createdAt;
        this.walletId = walletId;
    }

    public Transaction(Long walletId,Long ref_id,BigDecimal amount,BigDecimal paid_amount,String status, String type,String description){
        this.walletId = walletId;
        this.refId=ref_id;
        this.amount=amount;
        this.createdAt = LocalDateTime.now();
        this.status=status;
        this.type=type;
        this.txnId= Utils.generateTransactionId();
        this.paidAmount=paid_amount;
        this.description=description;
    }

    public Transaction() {}

}
