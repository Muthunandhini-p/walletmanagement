package com.example.digital_wallet.service;

import com.example.digital_wallet.domain.Wallet;
import com.example.digital_wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    public Optional<Wallet> getWalletById(Long id) {
        return walletRepository.findById(id);
    }

    public Optional<Wallet> getWalletByUserId(Long userId) {
        return walletRepository.findByUserId(userId);
    }
}
