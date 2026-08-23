package com.trackfolio.crud.rest;
import com.trackfolio.crud.entity.Asset;
import com.trackfolio.crud.entity.Holding;
import com.trackfolio.crud.entity.Portfolio;
import com.trackfolio.crud.entity.Transaction;

import com.trackfolio.crud.services.PortfolioService;
import com.trackfolio.crud.services.AssetService;
import com.trackfolio.crud.services.HoldingService;
import com.trackfolio.crud.services.TransactionService;

import tools.jackson.databind.ser.jdk.JDKArraySerializers.LongArraySerializer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DemoController {
    private final PortfolioService portfolioService;
    private final AssetService assetService;
    private final HoldingService holdingService;
    private final TransactionService transactionService;
    
    @Autowired
    public DemoController(PortfolioService portfolioService, AssetService assetService, HoldingService holdingService, TransactionService transactionService) {
        this.portfolioService = portfolioService;
        this.assetService = assetService;
        this.holdingService = holdingService;
        this.transactionService = transactionService;
    }

    // Portfolio CRUD operations
    @PostMapping("/portfolios")
    public Portfolio createPortfolio(@RequestBody Portfolio portfolio) {
        return portfolioService.createPortfolio(portfolio);
    }

    @GetMapping("/portfolios")
    public List<Portfolio> findAll() {
        return portfolioService.findAll();
    }

    @GetMapping("/portfolios/{id}")
    public Portfolio findById(@PathVariable Long id) {
        Portfolio portfolio = portfolioService.findById(id);

        if (portfolio == null) {
            throw new RuntimeException("Portfolio id not found - " + id);
        }

        return portfolio;
    }

    @PutMapping("/portfolios/{id}")
    public Portfolio updatePortfolio(@PathVariable Long id, @RequestBody Portfolio portfolio) {
        Portfolio existingPortfolio = portfolioService.findById(id);

        if (existingPortfolio == null) {
            throw new RuntimeException("Portfolio id not found - " + id);
        }
        
        portfolio.setId(id);
        return portfolioService.createPortfolio(portfolio);
    }

    @DeleteMapping("/portfolios/{id}")
    public String deleteById(@PathVariable Long id) {
        Portfolio portfolio = portfolioService.findById(id);

        if (portfolio == null) {
            throw new RuntimeException("Portfolio id not found - " + id);
        }

        portfolioService.deleteById(id);

        return "Deleted portfolio id - " + id;
    }

    // Asset CRUD operations
    @PostMapping("/assets")
    public Asset createAsset(@RequestBody Asset asset) {
        return assetService.createAsset(asset);
    }

    @GetMapping("/assets")
    public List<Asset> findAllAssets() {
        return assetService.findAll();
    }

    @GetMapping("/assets/{id}")
    public Asset findAssetById(@PathVariable Long id) {
        return assetService.findById(id);
    }

    @PutMapping("/assets/{id}")
    public Asset updateAsset(@PathVariable Long id, @RequestBody Asset asset) {
        Asset existingAsset = assetService.findById(id);

        if (existingAsset == null) {
            throw new RuntimeException("Asset id not found - " + id);
        }

        asset.setId(id);
        return assetService.createAsset(asset);
    }

    @DeleteMapping("/assets/{id}")
    public String deleteAssetById(@PathVariable Long id) {
        Asset asset = assetService.findById(id);

        if (asset == null) {
            throw new RuntimeException("Asset id not found - " + id);
        }

        assetService.deleteById(id);

        return "Deleted asset id - " + id;
    }

    // Holding CRUD operations
    @GetMapping("/portfolios/{id}/holdings")
    public List<Holding> findHoldingsByPortfolioId(@PathVariable Long id) {
        return holdingService.findByPortfolioId(id);
    }

    // Transactions CRUD operations
    @PostMapping("/transactions")
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionService.createTransaction(transaction);
    }
}