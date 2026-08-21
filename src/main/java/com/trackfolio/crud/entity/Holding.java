package com.trackfolio.crud.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Holdings {
    // FIELDS
    @Id
    @GeneratedValue
    private Long id;

    // holdings ->-- asset
    // one asset can be held in many portfolios, but one holding is for one asset
    @ManyToOne
    private Asset asset; 

    // holdings ->-- portfolio
    // one portfolio can hold many assets, but one holding is for one portfolio
    @ManyToOne
    private Portfolio portfolio; 

    private int quantity; // number of shares held

    private BigDecimal averageCost; // price at which the asset was purchased

    // GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getAverageCost() {
        return averageCost;
    }

    public void setAverageCost(BigDecimal averageCost) {
        this.averageCost = averageCost;
    }
}