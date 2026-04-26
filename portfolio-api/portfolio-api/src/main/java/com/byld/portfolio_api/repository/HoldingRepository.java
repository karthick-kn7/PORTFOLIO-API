package com.byld.portfolio_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.byld.portfolio_api.entity.Holding;

public interface HoldingRepository extends JpaRepository<Holding, UUID> {

    Optional<Holding> findByPortfolioIdAndSymbol(UUID portfolioId, String symbol);
}