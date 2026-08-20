package com.trackfolio.crud.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackfolio.crud.entity.Portfolio;
import com.trackfolio.crud.repository.PortfolioRepository;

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
}
