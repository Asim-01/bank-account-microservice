package com.bank.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Account extends PanacheEntity {
    public String accountNumber;
    public String accountHolder;
    public BigDecimal balance;
    
    public Account() {}
    
    public Account(String accountNumber, String accountHolder, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
}