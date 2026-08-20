package com.trackfolio.crud.repository;

import com.trackfolio.crud.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    // pass
}