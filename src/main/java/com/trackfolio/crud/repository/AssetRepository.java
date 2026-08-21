package com.trackfolio.crud.repository;

import com.trackfolio.crud.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    // pass
} 