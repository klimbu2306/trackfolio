package com.trackfolio.crud.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.trackfolio.crud.entity.Holding;
import com.trackfolio.crud.repository.HoldingRepository;

@Service
public class HoldingService {
    // FIELDS
    private final HoldingRepository holdingRepository;

    public HoldingService(HoldingRepository holdingRepository) {
        this.holdingRepository = holdingRepository;
    }

    public Holding createHolding(Holding holding) {
        return holdingRepository.save(holding);
    }

    public void deleteHolding(Long id) {
        holdingRepository.deleteById(id);
    }

    public Holding updateHolding(Holding holding) {
        return holdingRepository.save(holding);
    }

    public List<Holding> findByPortfolioId(Long portfolioId) {
        return holdingRepository.findByPortfolio_Id(portfolioId);
    }

    public static Holding findByPortfolio_IdAndAsset_Id(Long id, Long id2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByPortfolio_IdAndAsset_Id'");
    }
}