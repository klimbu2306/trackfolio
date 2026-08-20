package com.trackfolio.crud.rest;
import com.trackfolio.crud.entity.Portfolio;
import com.trackfolio.crud.services.PortfolioService;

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

@RestController
public class DemoController {
    private final PortfolioService portfolioService;

    @Autowired
    public DemoController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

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
}
