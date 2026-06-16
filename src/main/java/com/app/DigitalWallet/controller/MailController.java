/* package com.app.DigitalWallet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.DigitalWallet.walletServise.EmailService;

@RestController
public class MailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/test-mail")
    public String sendMail(){
        emailService.sendEmail("amarbhise59@gmail.com","Digital Wallet Test", "Email Successfully Sent From Amar Rama Bhise");
    
        return "Mail Send Successfully";

    }

}
 */