package com.app.DigitalWallet.walletServise;

import org.springframework.stereotype.Service;

@Service
public class SmsService {

    public void sendSms(String mobileNumber,String message){


         // Abhi demo ke liye console me print karenge
        System.out.println("================================");
        System.out.println("SMS SENT");
        System.out.println("Mobile No : " + mobileNumber);
        System.out.println("Message : ");
        System.out.println(message);
        System.out.println("================================");
    }



}
