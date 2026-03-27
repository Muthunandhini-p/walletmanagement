package com.example.digital_wallet.service;

import com.example.digital_wallet.domain.Category;
import com.example.digital_wallet.domain.Transaction;
import com.example.digital_wallet.domain.TransactionType;
import com.example.digital_wallet.domain.Wallet;
import com.example.digital_wallet.dto.TransactionRequest;
import com.example.digital_wallet.repository.CategoryRepository;
import com.example.digital_wallet.repository.TransactionRepository;
import com.example.digital_wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public Transaction processDeposit(TransactionRequest request) {
        Wallet wallet = walletRepository.findById(request.getWalletId())
                .orElseThrow(() -> new IllegalArgumentException("Wallet not found"));

        wallet.setBalance(wallet.getBalance().add(request.getAmount()));
        walletRepository.save(wallet);

        Transaction transaction = new Transaction();
        transaction.setWallet(wallet);
        transaction.setType(TransactionType.DEPOSIT);
        transaction.setAmount(request.getAmount());
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setDescription(request.getDescription() != null ? request.getDescription() : "Deposit");
        
        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction processExpense(TransactionRequest request) {
        Wallet wallet = walletRepository.findById(request.getWalletId())
                .orElseThrow(() -> new IllegalArgumentException("Wallet not found"));

        if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Insufficient funds for this expense");
        }

        Category category = null;
        if (request.getCategoryId() != null) {
            category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        }

        wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
        walletRepository.save(wallet);

        Transaction transaction = new Transaction();
        transaction.setWallet(wallet);
        transaction.setType(TransactionType.EXPENSE);
        transaction.setAmount(request.getAmount());
        transaction.setCategory(category);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setDescription(request.getDescription() != null ? request.getDescription() : "Expense");
        
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionHistory(Long walletId) {
        return transactionRepository.findByWalletIdOrderByTimestampDesc(walletId);
    }
}
