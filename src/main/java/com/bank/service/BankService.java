package com.bank.service;

import com.bank.entity.Account;
import com.bank.entity.Transaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.inject.Named;
import org.apache.camel.Header;  // ADDED: Import Camel Header annotation

@ApplicationScoped
@Named("bankService") 
public class BankService {
    
    @Transactional
    public Account createAccount(@Header("number") String accountNumber, @Header("holder") String holder, @Header("balance") String balanceStr) { 
        BigDecimal initial = new BigDecimal(balanceStr);
        Account account = new Account(accountNumber, holder, initial);
        account.persist();
        return account;
    }
    
    @Transactional
    public Account updateAccount(@Header("accountNumber") String accountNumber, @Header("holder") String newHolder) { 
        Account account = Account.find("accountNumber", accountNumber).firstResult();
        if (account != null) {
            account.accountHolder = newHolder;
        }
        return account;
    }
    
    @Transactional
    public Account deposit(@Header("accountNumber") String accountNumber, @Header("amount") String amountStr) {
        BigDecimal amount = new BigDecimal(amountStr);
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
    public Account withdraw(@Header("accountNumber") String accountNumber, @Header("amount") String amountStr) { 
        BigDecimal amount = new BigDecimal(amountStr); 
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
    public String transfer(@Header("from") String from, @Header("to") String to, @Header("amount") String amountStr) {
        BigDecimal amount = new BigDecimal(amountStr); 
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
        
        return "Transfer completed successfully from " + from + " to " + to;
    }
    
    @Transactional
    public List<Account> listAllAccounts() {
        return Account.listAll();
    }

    @Transactional
    public List<Transaction> listAllTransactions() {
        return Transaction.listAll();
    }
}