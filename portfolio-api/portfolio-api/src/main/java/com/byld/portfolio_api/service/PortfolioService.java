package com.byld.portfolio_api.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.byld.portfolio_api.entity.Holding;
import com.byld.portfolio_api.entity.Portfolio;
import com.byld.portfolio_api.entity.Sip;
import com.byld.portfolio_api.exception.InsufficientQuantityException;
import com.byld.portfolio_api.repository.HoldingRepository;
import com.byld.portfolio_api.repository.PortfolioRepository;
import com.byld.portfolio_api.repository.SipRepository;

@Service
public class PortfolioService {

    private final PortfolioRepository repository;
    private final HoldingRepository holdingRepository;
    private final SipRepository sipRepository;

    // ✅ ONLY ONE constructor
    public PortfolioService(PortfolioRepository repository,
                            HoldingRepository holdingRepository,
                            SipRepository sipRepository) {
        this.repository = repository;
        this.holdingRepository = holdingRepository;
        this.sipRepository = sipRepository;
    }

    public Portfolio create(String clientName, String riskProfile) {

        Portfolio portfolio = Portfolio.builder()
                .id(UUID.randomUUID())
                .clientName(clientName)
                .riskProfile(riskProfile)
                .cashBalance(BigDecimal.ZERO)
                .createdAt(LocalDateTime.now())
                .build();

        return repository.save(portfolio);
    }

    public Portfolio getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));
    }

    public Holding buy(UUID portfolioId, String symbol, BigDecimal quantity, BigDecimal price) {

        Holding holding = holdingRepository
                .findByPortfolioIdAndSymbol(portfolioId, symbol)
                .orElse(null);

        if (holding == null) {
            holding = Holding.builder()
                    .id(UUID.randomUUID())
                    .portfolioId(portfolioId)
                    .symbol(symbol)
                    .quantity(quantity)
                    .avgPrice(price)
                    .build();
        } else {

            BigDecimal totalCost = holding.getQuantity().multiply(holding.getAvgPrice())
                    .add(quantity.multiply(price));

            BigDecimal totalQty = holding.getQuantity().add(quantity);

            BigDecimal newAvg = totalCost.divide(totalQty, 4, RoundingMode.HALF_UP);

            holding.setQuantity(totalQty);
            holding.setAvgPrice(newAvg);
        }

        return holdingRepository.save(holding);
    }

    public Holding sell(UUID portfolioId, String symbol, BigDecimal quantity) {

        Holding holding = holdingRepository
                .findByPortfolioIdAndSymbol(portfolioId, symbol)
                .orElseThrow(() -> new RuntimeException("Holding not found"));

        if (holding.getQuantity().compareTo(quantity) < 0) {
            throw new InsufficientQuantityException("Not enough quantity to sell");
        }

        BigDecimal remaining = holding.getQuantity().subtract(quantity);
        holding.setQuantity(remaining);

        return holdingRepository.save(holding);
    }

    
    public Sip createSip(UUID portfolioId, String symbol, BigDecimal amount,
                         String cadence, LocalDate startDate) {

        Sip sip = Sip.builder()
                .id(UUID.randomUUID())
                .portfolioId(portfolioId)
                .symbol(symbol)
                .amount(amount)
                .cadence(cadence)
                .startDate(startDate)
                .build();

        return sipRepository.save(sip);
    }
}