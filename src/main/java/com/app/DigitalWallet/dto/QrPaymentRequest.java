package com.app.DigitalWallet.dto;

import java.math.BigDecimal;

public class QrPaymentRequest {

    private String senderUsername;
    private String qrData;
    private BigDecimal amount;
    private String note;

    public QrPaymentRequest(){

    }

    public QrPaymentRequest(String senderUsername, String qrData, BigDecimal amount,String note) {
        this.note=note;
        this.senderUsername = senderUsername;
        this.qrData = qrData;
        this.amount = amount;
    }

    public String getNote(){
        return note;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public String getQrData() {
        return qrData;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setNote(String note){
        this.note=note;
    }

    public void setSenderUsername(String senderUsername) {
        this.senderUsername = senderUsername;
    }

    public void setQrData(String qrData) {
        this.qrData = qrData;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    



}
