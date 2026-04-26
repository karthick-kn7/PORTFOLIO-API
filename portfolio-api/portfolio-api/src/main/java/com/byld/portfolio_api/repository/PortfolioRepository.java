package com.byld.portfolio_api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.byld.portfolio_api.entity.Portfolio;

public interface PortfolioRepository extends JpaRepository<Portfolio, UUID> {
}