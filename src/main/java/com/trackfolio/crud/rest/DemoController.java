package com.trackfolio.crud.rest;
import com.trackfolio.crud.services.PortfolioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private final PortfolioService portfolioService;

    @Autowired
    public DemoController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/portfolio-service")
    public PortfolioService getPortfolioService() {
        return portfolioService;
    }
}
