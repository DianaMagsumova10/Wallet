package com.example.wallet.service;


import com.example.wallet.dto.WalletDtoRequest;
import com.example.wallet.dto.WalletDtoResponse;
import com.example.wallet.entity.OperationType;
import com.example.wallet.entity.Wallet;
import com.example.wallet.exception.InsufficientFundsException;
import com.example.wallet.exception.InvalidRequestException;
import com.example.wallet.exception.WalletNotFoundException;
import com.example.wallet.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class WalletService {
    private final WalletRepository walletRepository;

    @Autowired
    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional(readOnly = true)
    public WalletDtoResponse getBalance(UUID id) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id));
        return new WalletDtoResponse(id.toString(), wallet.getBalance());
    }

    @Transactional
    public WalletDtoResponse updateBalance(WalletDtoRequest request) {
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidRequestException("Amount must be positive");
        }

        UUID id;
        try {
            id = UUID.fromString(request.getWalletId());
        } catch (IllegalArgumentException e) {
            throw new InvalidRequestException("Invalid UUID format");
        }

        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id));

        BigDecimal newBalance;
        switch (request.getOperationType()) {
            case DEPOSIT:
                newBalance = wallet.getBalance().add(request.getAmount());
                break;
            case WITHDRAW:
                if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                    throw new InsufficientFundsException();
                }
                newBalance = wallet.getBalance().subtract(request.getAmount());
                break;
            default:
                throw new InvalidRequestException("Unknown operation type");
        }

        wallet.setBalance(newBalance);
        walletRepository.save(wallet);

        return new WalletDtoResponse(id.toString(), newBalance);
    }
}