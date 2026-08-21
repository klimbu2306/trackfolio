package com.trackfolio.crud.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackfolio.crud.entity.Asset;
import com.trackfolio.crud.entity.Portfolio;
import com.trackfolio.crud.repository.AssetRepository;

@Service
public class AssetService {
    // import asset repo
    private final AssetRepository assetRepository;

    // constructor injection
    @Autowired
    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public List<Asset> findAll() {
        return assetRepository.findAll();
    }

    public Asset findById(Long id) {
        return assetRepository.findById(id).orElse(null);
    }
    
    public Asset deleteById(Long id) {
        Asset asset = findById(id);
        if (asset != null) {
            assetRepository.deleteById(id);
        }
        return asset;
    }
}