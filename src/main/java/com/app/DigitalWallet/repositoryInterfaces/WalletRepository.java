package com.app.DigitalWallet.repositoryInterfaces;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.DigitalWallet.entity.Wallet;
@Repository
public interface WalletRepository extends JpaRepository <Wallet,Long>{

    Optional<Wallet> findByUsername(String username);

    Optional<Wallet> findByAccountNumber(String accountNumber);

    Optional<Wallet> findByUpiId(String upiId);

}
