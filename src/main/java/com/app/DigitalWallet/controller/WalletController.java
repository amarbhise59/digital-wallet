package com.app.DigitalWallet.controller;


import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.DigitalWallet.dto.QrPaymentRequest;
import com.app.DigitalWallet.entity.Transaction;
import com.app.DigitalWallet.entity.Wallet;
import com.app.DigitalWallet.walletServise.WalletService;   

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    @Autowired
    private WalletService walletService;

// Create a new wallet account
    @PostMapping("/create")
    public ResponseEntity<Wallet> creatWallet(@RequestBody Wallet wallet){
        return ResponseEntity.ok(walletService.createWallet(wallet));

    }

// Featch wallet balance details
    @GetMapping("/{username}")
    public ResponseEntity<Wallet> getWallet(@PathVariable String username){
    return ResponseEntity.ok(walletService.getWalletByUsername(username));

    }

// Deposit money into a wallet
@PostMapping("/{username}/deposit")
    public ResponseEntity<Wallet> depositMoney(@PathVariable String username,@RequestBody Map<String,Object> request){
        BigDecimal amount = new BigDecimal(request.get("amount").toString());
        String note = request.get("note").toString();
        return ResponseEntity.ok(walletService.addMoney(username,amount,note));

    }

    // Send money to another user
    @PostMapping("/transfer")
    public ResponseEntity<String> transferMoney(@RequestBody Map<String, Object> request){

        try{
        String sender =(String) request.get("senderUsername");
        String receiver = (String) request.get("receiverUsername");
        BigDecimal amount = new BigDecimal(request.get("amount").toString());
        String note =(String)request.get("note");


        walletService.transferMoney(sender,receiver,amount,note);
        return ResponseEntity.ok("Transfer successful..!!");

        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    // get a user's transaction statement
    @GetMapping("/{username}/transaction")
    public ResponseEntity<List<Transaction>> getHistory(@PathVariable String username) {
        return ResponseEntity.ok(walletService.getTransactionHistory(username));
    }

    @GetMapping("/wallet/{username}/qr")
    public ResponseEntity<String> getQr(@PathVariable String username) throws Exception {
    return ResponseEntity.ok(walletService.generateWalletQR(username));
}

@PostMapping("/wallet/pay")
public ResponseEntity<String> payViaQr(@RequestBody QrPaymentRequest request) {

    walletService.payViaQr(
            request.getSenderUsername(),
            request.getQrData(),
            request.getAmount(),
            request.getNote()
        
    );

    return ResponseEntity.ok("Payment Successful");
}

// Login Api

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Map<String,String>request){
    try{

        String username = request.get("username");
        String password = request.get("password");

        Wallet wallet = walletService.login(username,password);
         return ResponseEntity.ok(wallet);
    }catch(RuntimeException e){
        return ResponseEntity.badRequest().body(e.getMessage());
}

 

}
}
