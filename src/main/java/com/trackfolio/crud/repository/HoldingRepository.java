package com.trackfolio.crud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trackfolio.crud.entity.Holding;

public interface HoldingRepository extends JpaRepository<Holding, Long> {
    // JPA will auto-generate the implementation for this method based on the method name
    public List<Holding> findByPortfolio_Id(Long portfolioId);

    public Holding findByPortfolio_IdAndAsset_Id(Long portfolioId, Long assetId);
}