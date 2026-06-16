package com.app.DigitalWallet.repositoryInterfaces;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.DigitalWallet.entity.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository <Transaction, Long> {

    List<Transaction> findBySenderUsernameOrReceiverUsername(String sender, String receiver);
}
