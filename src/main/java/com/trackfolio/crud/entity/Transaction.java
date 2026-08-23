package com.trackfolio.crud.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Transaction {
    // FIELDS
    @Id
    @GeneratedValue
    private Long id;

    // transactions ->-- portfolio
    // one portfolio can have many transactions, but one transaction is for one portfolio
    @ManyToOne
    private Portfolio portfolio; // the portfolio associated with the transaction
   
    // transactions ->-- asset
    // one asset can be involved in many transactions, but one transaction is for one asset
    @ManyToOne
    private Asset asset; // the asset associated with the transaction
   
    @Enumerated(EnumType.STRING)
    private TransactionType type; // the type of transaction (buy/sell)
   
    private int quantity; // the number of shares involved in the transaction

    private BigDecimal price; // the price at which the transaction occurred

    private LocalDateTime timestamp; // the date of the transaction

    // GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
