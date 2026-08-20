package com.trackfolio.crud.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackfolio.crud.entity.Portfolio;
import com.trackfolio.crud.repository.PortfolioRepository;

import java.util.List;

@Service
public class PortfolioService {
    // import portfolio repo 
    private final PortfolioRepository portfolioRepository;

    @Autowired
    public PortfolioService(PortfolioRepository portfolioRepository) {
        this.portfolioRepository = portfolioRepository;
    }

    public Portfolio createPortfolio(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    public List<Portfolio> findAll() {
        return portfolioRepository.findAll();
    }

    public Portfolio findById(Long id) {
        return portfolioRepository.findById(id).orElse(null);
    }

    public Portfolio deleteById(Long id) {
        Portfolio portfolio = findById(id);
        if (portfolio != null) {
            portfolioRepository.deleteById(id);
        }
        return portfolio;
    }
}
