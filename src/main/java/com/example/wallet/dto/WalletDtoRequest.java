package com.example.wallet.dto;

import com.example.wallet.entity.OperationType;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class WalletDtoRequest {
    private String walletId;
    private OperationType operationType;
    private BigDecimal amount;

    public WalletDtoRequest() {
    }

    public WalletDtoRequest(String walletId, OperationType operationType, BigDecimal amount) {
        this.walletId = walletId;
        this.operationType = operationType;
        this.amount = amount;
    }

    public String getWalletId() {
        return walletId;
    }

    public void setWalletId(String walletId) {
        this.walletId = walletId;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WalletDtoRequest that = (WalletDtoRequest) o;
        return Objects.equals(walletId, that.walletId) && operationType == that.operationType && Objects.equals(amount, that.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(walletId, operationType, amount);
    }

    @Override
    public String toString() {
        return "WalletDtoRequest{" +
                "walletId='" + walletId + '\'' +
                ", operationType=" + operationType +
                ", amount=" + amount +
                '}';
    }
}
