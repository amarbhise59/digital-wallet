package com.app.DigitalWallet.walletServise;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.DigitalWallet.QRUtility.QrCodeGenerator;
import com.app.DigitalWallet.entity.Transaction;
import com.app.DigitalWallet.entity.Wallet;
import com.app.DigitalWallet.repositoryInterfaces.TransactionRepository;
import com.app.DigitalWallet.repositoryInterfaces.WalletRepository;

import jakarta.transaction.Transactional;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private SmsService smsService;

    @Autowired
    private TransactionLogService transactionLogService;
 
    @Autowired
    private PasswordEncoder passwordEncoder;


    // Create a brand new wallet account
    public Wallet createWallet(Wallet wallet){

       wallet.setPassword(passwordEncoder.encode(wallet.getPassword())
    );
     // Acco no generat
    wallet.setAccountNumber(generateAccountNumber());

    // Upi Generat
    wallet.setUpiId(generateUpiId(wallet.getUsername()));

        Wallet savedWallet = walletRepository.save(wallet);
        try{
            String maskedAccNo = "XXXXXX"
                + savedWallet.getAccountNumber()
                .substring(savedWallet.getAccountNumber().length() - 4);

        String welcomeMessage =
                "Dear " + savedWallet.getUsername() + ",\n\n"
                + "Thank you for choosing Digital Wallet.\n\n"
                + "Your wallet account has been opened successfully as per the details below:\n\n"
                + "Customer Name : " + savedWallet.getUsername() + "\n"
                + "Account Number : " + maskedAccNo + "\n"
                + "UPI ID : " + savedWallet.getUpiId() + "\n"
                + "Wallet Status : ACTIVE\n"
                + "Available Balance : INR " + savedWallet.getBalance() + "\n\n"
                + "You can now add money, transfer funds, receive payments and use QR-based transactions.\n\n"
                + "Please keep your account credentials secure and do not share them with anyone.\n\n"
                + "This is a system generated notification. Please do not reply.\n\n"
                + "Regards,\n"
                + "Digital Wallet Team";
               // + "Swami Software Pvt";

        emailService.sendEmail(
                savedWallet.getEmail(),
                "Account Opening Confirmation",
                welcomeMessage);

                // SMS Start
        String smsMessage =
                "Welcome to Digital Wallet.\n"
                + "A/C No: " + maskedAccNo + "\n"
                + "UPI ID: " + savedWallet.getUpiId() + "\n"
                + "Status: ACTIVE\n"
                + "Balance: INR " + savedWallet.getBalance();

        smsService.sendSms(
                savedWallet.getMobileNumber(),
                smsMessage);


        }catch(Exception e){
            System.out.println("Welcome Email Failed"+ e.getMessage());
        }
         return savedWallet;
    }



    // Fetch wallet details by looking up username
    public Wallet getWalletByUsername(String username){
        return walletRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Wallet not found for user"+ username));
        
    }



    // Deposit money into a wallet safely
  @Transactional
public Wallet addMoney(String username,
                       BigDecimal amount,
                       String note) {

    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException(
                "Deposit amount must be greater than zero");
    }

    Wallet wallet = getWalletByUsername(username);

    wallet.setBalance(
            wallet.getBalance().add(amount)
    );

    walletRepository.save(wallet);

    String txnId = "TXN-" + System.currentTimeMillis();

    Transaction tx = new Transaction(
            username,
            username,
            amount,
            LocalDateTime.now(),
            txnId,
            "SUCCESS",
            wallet.getUpiId(),
            wallet.getUpiId(),
            note
    );

    transactionRepository.save(tx);

    return wallet;
}



// Transfer funds securely between two distinct wallets
   @Transactional
public void transferMoney(String senderUsername,String receiverUsername,
BigDecimal amount,String note) {

// Validation
if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
    throw new IllegalArgumentException(
            "Transfer amount must be greater than zero");
}

if (senderUsername.equalsIgnoreCase(receiverUsername)) {
    throw new IllegalArgumentException(
            "You cannot transfer money to your own wallet");
}

Wallet sender = getWalletByUsername(senderUsername);
Wallet receiver = getWalletByUsername(receiverUsername);

String txnId = "TXN-" + System.currentTimeMillis();

// Insufficient Balance Check
if (sender.getBalance().compareTo(amount) < 0) {

    Transaction failedTx = new Transaction(
            senderUsername,
            receiverUsername,
            amount,
            LocalDateTime.now(),
            txnId,
            "FAILED",
            sender.getUpiId(),
            receiver.getUpiId(),
            note
            
    );

    transactionLogService.saveTransaction(failedTx);

    try {
        emailService.sendEmail(
                sender.getEmail(),
                "Transaction Failed",
                "Hello " + sender.getUsername()
                        + ",\n\nYour transfer of Rs."
                        + amount
                        + " to "
                        + receiverUsername
                        + " failed due to insufficient balance."
        );
    } catch (Exception e) {
        System.out.println(
                "Failed to send failure email: "
                        + e.getMessage());
    }

       throw new RuntimeException(
              "Transaction failed: Insufficient balance");
}

// Update Balances
sender.setBalance(sender.getBalance().subtract(amount));
receiver.setBalance(receiver.getBalance().add(amount));

walletRepository.save(sender);
walletRepository.save(receiver);

// Save Successful Transaction
Transaction successTx = new Transaction(
        senderUsername,
        receiverUsername,
        amount,
        LocalDateTime.now(),
        txnId,
        "SUCCESS",
        sender.getUpiId(),
        receiver.getUpiId(),
        note
);

transactionRepository.save(successTx);

// Email Notifications
try {
    String  senderMaskedAccNo = "XXXXXX" + sender.getAccountNumber()
          .substring(sender.getAccountNumber().length() -  4);
    
    String receiverMaskedAccNo = "XXXXXX" + receiver.getAccountNumber()
           .substring(receiver.getAccountNumber().length() - 4);      

    // Sender Mail
  String senderMessage =
    "Dear Customer,\n\n"
    + "Thank you for using Digital Wallet.\n\n"
    + "Your wallet has been debited as per the details given below:\n\n"
    + "Account No.: " + senderMaskedAccNo + "\n"
    + "Amount: INR " + amount + "\n"
    + "Transaction Ref No.: " + txnId + "\n"
    + "Date: " + LocalDateTime.now().toLocalDate() + "\n"
    + "Transferred To: " + receiver.getUsername() + "\n\n"
    + "Available Balance: INR " + sender.getBalance() + "\n\n"
    + "This is a system generated notification. Please do not reply.\n\n"
    + "Regards,\n"
    + "Digital Wallet Team";


    emailService.sendEmail(
        sender.getEmail(),
        "NEFT Transaction",
        senderMessage
);

    // Receiver Mail
   String receiverMessage =
    "Dear Customer,\n\n"
    + "Thank you for using Digital Wallet.\n\n"
    + "Your wallet has been credited as per the details given below:\n\n"
    + "Account No.: " + receiverMaskedAccNo + "\n"
    + "Amount: INR " + amount + "\n"
    + "Transaction Ref No.: " + txnId + "\n"
    + "Date: " + LocalDateTime.now().toLocalDate() + "\n"
    + "Received From: " + sender.getUsername() + "\n\n"
    + "Available Balance: INR " + receiver.getBalance() + "\n\n"
    + "This is a system generated notification. Please do not reply.\n\n"
    + "Regards,\n"
    + "Digital Wallet Team";

emailService.sendEmail(
        receiver.getEmail(),
        "Money Received",
        receiverMessage
);

} catch (Exception e) {
    System.out.println(
            "Email sending failed: "
                    + e.getMessage());
}

System.out.println(
        "Transaction completed successfully. ID: "
                + txnId);

}





// Transaction History
public List<Transaction> getTransactionHistory(String username){
    return transactionRepository
            .findBySenderUsernameOrReceiverUsername(
                    username,
                    username
            );
}



// Generat QR Code 
public String generateWalletQR(String username) throws Exception {

    Wallet wallet = getWalletByUsername(username);

    String qrData = wallet.getUpiId() + "|" + wallet.getUsername();

    String filePath = "qr_" + username + ".png";

    QrCodeGenerator.generateQRCodeImage(
            qrData,
            300,
            300,
            filePath
    );

    return filePath;
}



//Generate Account Number
private String generateAccountNumber(){
    String accountNumber;
    do{
        accountNumber = String.valueOf( 1000000000L +(long)(Math.random()*9000000000L));

    }while(walletRepository.findByAccountNumber(accountNumber).isPresent());
    return accountNumber;
}



// Generate UPI ID
public String generateUpiId(String username){

    String upiId;
    do{
        upiId = username.toLowerCase().replaceAll("\\s+", "")
        + "@digitalwallet";

    }while(walletRepository.findByUpiId(upiId).isPresent());
    return upiId;
}

@Transactional
public void payViaQr(String senderUsername, String qrData, BigDecimal amount,String note) {

    String receiverUpi = qrData.split("\\|")[0];

    Wallet sender = getWalletByUsername(senderUsername);

    Wallet receiver = walletRepository.findByUpiId(receiverUpi)
            .orElseThrow(() -> new RuntimeException("Receiver not found"));

    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new RuntimeException("Invalid amount");
    }

    if (sender.getBalance().compareTo(amount) < 0) {
        throw new RuntimeException("Insufficient balance");
    }

    sender.setBalance(sender.getBalance().subtract(amount));
    receiver.setBalance(receiver.getBalance().add(amount));

    walletRepository.save(sender);
    walletRepository.save(receiver);

    String txnId = "TXN-" + System.currentTimeMillis();

    Transaction tx = new Transaction(
            sender.getUsername(),
            receiver.getUsername(),
            amount,
            LocalDateTime.now(),
            txnId,
            "SUCCESS",
            sender.getUpiId(),
            receiver.getUpiId(),
            note

    );
    

    transactionRepository.save(tx);
}

// Login Method
public Wallet login(String username,String password){


    Wallet wallet = walletRepository.findByUsername(username)
    .orElseThrow(() -> new RuntimeException("User Not Found"));

    if (!passwordEncoder.matches(password, wallet.getPassword())) {
        throw new RuntimeException("Invalid Password");
        
    }

    return wallet;
}




}


