package com.trackfolio.crud.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.trackfolio.crud.entity.Asset;
import com.trackfolio.crud.entity.Holding;
import com.trackfolio.crud.entity.Portfolio;
import com.trackfolio.crud.entity.Transaction;
import com.trackfolio.crud.entity.TransactionType;

import com.trackfolio.crud.repository.AssetRepository;
import com.trackfolio.crud.repository.HoldingRepository;
import com.trackfolio.crud.repository.PortfolioRepository;
import com.trackfolio.crud.repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {
    // FIELDS
    private final TransactionRepository transactionRepository;
    private final PortfolioRepository portfolioRepository;
    private final AssetRepository assetRepository;
    private final HoldingRepository holdingRepository;

    public TransactionService(PortfolioRepository portfolioRepository, AssetRepository assetRepository, TransactionRepository transactionRepository, HoldingRepository holdingRepository) {
        this.transactionRepository = transactionRepository;
        this.portfolioRepository = portfolioRepository;
        this.assetRepository = assetRepository;
        this.holdingRepository = holdingRepository;
    }

    @Transactional
    public Transaction createTransaction(Transaction transaction) {
        // Make sure portfolio and assets actually exist before creating transaction
        Portfolio portfolio = portfolioRepository.findById(transaction.getPortfolio().getId()).orElse(null);
        Asset asset = assetRepository.findById(transaction.getAsset().getId()).orElse(null);
        
        // Validate that the portfolio and asset exist
        if (portfolio == null || asset == null) {
            throw new IllegalArgumentException("Portfolio or Asset not found");
        }
        
        // Check to see if the price & quantity is valid, to prevent financial fraud
        if (transaction.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        if (transaction.getPrice() == null ||
            transaction.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }

        // Mark timestamp of transaction to current time 
        transaction.setTimestamp(LocalDateTime.now());

        // Just double check and verify that the portfolio and asset exist before creating the transaction
        transaction.setPortfolio(portfolio);
        transaction.setAsset(asset);

        // Calculate how much to add or substract from holding
        TransactionType transactionType = transaction.getType();
        
        // Fetch relevant holding in transaction and add quantity directly
        Holding holding = holdingRepository.findByPortfolio_IdAndAsset_Id(portfolio.getId(), asset.getId());
        
        if (holding == null && transactionType == TransactionType.SELL) {
            throw new IllegalArgumentException("Cannot sell an asset that is not held in the portfolio");
        } else if (holding == null && transactionType == TransactionType.BUY) {
            // Create a new holding if it doesn't exist and it's a buy transaction
            holding = new Holding();
            holding.setPortfolio(portfolio);
            holding.setAsset(asset);
            holding.setQuantity(0);
            holding.setAverageCost(BigDecimal.ZERO);
        }

        // now perform transaction operation based on type of transaction
        BigDecimal newAverageCost;

        if (transactionType == null) {
            throw new IllegalArgumentException("Transaction type is required");
        }
        
        switch (transactionType) {
            case TransactionType.BUY:
                // calculate new average cost upon buying more shares of the same asset
                newAverageCost = (transaction.getPrice().multiply(BigDecimal.valueOf(transaction.getQuantity()))
                        .add(holding.getAverageCost().multiply(BigDecimal.valueOf(holding.getQuantity()))))
                        .divide(BigDecimal.valueOf(transaction.getQuantity() + holding.getQuantity()),
                                2,
                                RoundingMode.HALF_UP);
                holding.setAverageCost(newAverageCost);
                
                holding.setQuantity(holding.getQuantity() + transaction.getQuantity());
                holdingRepository.save(holding);
                break;
            case TransactionType.SELL:
                if (holding.getQuantity() < transaction.getQuantity()) {
                    throw new IllegalArgumentException("Not enough shares to sell");
                }
                
                holding.setQuantity(holding.getQuantity() - transaction.getQuantity());
                
                // delete holding if none left, else save it
                if (holding.getQuantity() == 0) {
                    holdingRepository.delete(holding);
                } else {
                    holdingRepository.save(holding);
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid transaction type");
        }

        // Update the holding quantity based on transaction type
        return transactionRepository.save(transaction);
    }
}
