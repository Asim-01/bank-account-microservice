package com.bank.service;

import com.bank.entity.Account;
import com.bank.entity.Transaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.inject.Named;

@ApplicationScoped
public class BankService {
    
    @Transactional
    public Account createAccount(String accountNumber, String holder, BigDecimal initial) {
        Account account = new Account(accountNumber, holder, initial);
        account.persist();
        return account;
    }
    
    @Transactional
    public Account updateAccount(String accountNumber, String newHolder) {
        Account account = Account.find("accountNumber", accountNumber).firstResult();
        if (account != null) {
            account.accountHolder = newHolder;
        }
        return account;
    }
    
    @Transactional
    public Account deposit(String accountNumber, BigDecimal amount) {
        Account account = Account.find("accountNumber", accountNumber).firstResult();
        if (account == null) {
            throw new RuntimeException("Account not found");
        }
        account.balance = account.balance.add(amount);
        
        Transaction txn = new Transaction();
        txn.toAccount = accountNumber;
        txn.amount = amount;
        txn.type = "DEPOSIT";
        txn.timestamp = LocalDateTime.now();
        txn.persist();
        
        return account;
    }
    
    @Transactional
    public Account withdraw(String accountNumber, BigDecimal amount) {
        Account account = Account.find("accountNumber", accountNumber).firstResult();
        if (account == null) {
            throw new RuntimeException("Account not found");
        }
        if (account.balance.compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        account.balance = account.balance.subtract(amount);
        
        Transaction txn = new Transaction();
        txn.fromAccount = accountNumber;
        txn.amount = amount;
        txn.type = "WITHDRAWAL";
        txn.timestamp = LocalDateTime.now();
        txn.persist();
        
        return account;
    }
    
    @Transactional
    public void transfer(String from, String to, BigDecimal amount) {
        Account fromAcc = Account.find("accountNumber", from).firstResult();
        Account toAcc = Account.find("accountNumber", to).firstResult();
        
        if (fromAcc == null || toAcc == null) {
            throw new RuntimeException("Account not found");
        }
        if (fromAcc.balance.compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        
        fromAcc.balance = fromAcc.balance.subtract(amount);
        toAcc.balance = toAcc.balance.add(amount);
        
        Transaction txn = new Transaction();
        txn.fromAccount = from;
        txn.toAccount = to;
        txn.amount = amount;
        txn.type = "TRANSFER";
        txn.timestamp = LocalDateTime.now();
        txn.persist();
    }
}