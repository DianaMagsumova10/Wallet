package com.example.wallet.dto;

import java.math.BigDecimal;

public class WalletDtoResponse {
    private String walletId;
    private BigDecimal balance;

    public WalletDtoResponse() {
    }

    public WalletDtoResponse(String walletId, BigDecimal balance) {
        this.walletId = walletId;
        this.balance = balance;
    }

    public String getWalletId() {
        return walletId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setWalletId(String walletId) {
        this.walletId = walletId;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "WalletDtoResponse{" +
                "walletId='" + walletId + '\'' +
                ", balance=" + balance +
                '}';
    }
}
