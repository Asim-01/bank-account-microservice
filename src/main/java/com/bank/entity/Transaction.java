package com.bank.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction extends PanacheEntity {
    public String fromAccount;
    public String toAccount;
    public BigDecimal amount;
    public String type;
    public LocalDateTime timestamp;
}