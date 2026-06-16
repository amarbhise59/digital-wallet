package com.app.DigitalWallet.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String  senderUsername;

    @Column(nullable = false)
    private String receiverUsername;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false, unique = true)
    private String transactionId;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String senderUpiId;

    @Column(nullable = false)
    private String receiverUpiId;

    @Column(length = 255, nullable =  true)
    private String note;

    
    public Transaction(){
    }

    public Transaction(String senderUsername, String receiverUsername, BigDecimal amount, LocalDateTime timestamp, 
        String transactionId, String status, String senderUpiId, String receiverUpiId,String note ){


        this.note=note;
        this.senderUpiId=senderUpiId;
        this.receiverUpiId=receiverUpiId;    
        this.transactionId=transactionId;
        this.status=status;
        this.senderUsername=senderUsername;
        this.receiverUsername=receiverUsername;
        this.amount=amount;
        this.timestamp=timestamp;

    }


    public String getNote(){
        return note;
    }

    public String getSenderUpiId(){
        return senderUpiId;
    }

    public String getReceiverUpiId(){
        return receiverUpiId;
    }
      

    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus() {
        return status;
    }

    public Long getId() {
        return id;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public String getReceiverUsername() {
        return receiverUsername;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSenderUsername(String senderUsername) {
        this.senderUsername = senderUsername;
    }

    public void setReceiverUsername(String receiverUsername) {
        this.receiverUsername = receiverUsername;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setSenderUpiId(String senderUpiId){
        this.senderUpiId=senderUpiId;
    }

    public void setReceiverUpiId(String receiverUpiId){

        this.receiverUpiId=receiverUpiId;
    }

    public void setNot(String note){
        this.note=note;
    }
    
}
