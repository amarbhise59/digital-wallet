package com.app.DigitalWallet.walletServise;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.app.DigitalWallet.entity.Transaction;
import com.app.DigitalWallet.repositoryInterfaces.TransactionRepository;

@Service
public class TransactionLogService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveTransaction(Transaction transaction) {
        transactionRepository.save(transaction);
    }
}