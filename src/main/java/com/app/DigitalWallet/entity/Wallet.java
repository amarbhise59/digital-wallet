package com.app.DigitalWallet.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Wallets")
public class Wallet {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
@Column( nullable = false, unique =  true)
  private String username;

@Column(nullable = false, unique = true)
  private String email;

@Column(nullable = false)
  private BigDecimal balance = BigDecimal.ZERO;

  @Column(nullable = false)
  private String password;

  @Column(unique = true, nullable = false)
  private String accountNumber;

  @Column(unique = true)
  private String upiId;

  @Column(nullable = false, unique = true)
  private String mobileNumber;



  public Wallet(){

  }

  public Wallet(String username, String email, BigDecimal balance, String password,String accountNumber, 
    String upiId,String mobileNumber){
    this.mobileNumber=mobileNumber;
    this.upiId=upiId;
    this.accountNumber= accountNumber;
    this.username = username;
    this. email = email;
    this.balance = balance;
    this.password=password;

  }

  public String getMobileNumber(){
    return mobileNumber;
  }

  public String getUpiId(){
    return upiId;
  }
  public String getAccountNumber() {
    return accountNumber;
  }


  public long getId() {
    return id;
  }

  public String getUsername() {
    return username;
  }

  public String getEmail() {
    return email;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public String getPassword() {
    return password;
  }
  

  public void setId(long id) {
    this.id = id;
  }

  public void setUserName(String username) {
    this.username = username;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public void setUpiId(String upiId){
    this.upiId=upiId;
  }
  
  public void setMobileNumber(String mobileNumber){
    this.mobileNumber= mobileNumber;
  }
  

  

  



}
