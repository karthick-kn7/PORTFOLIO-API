package com.byld.portfolio_api.service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.byld.portfolio_api.entity.Sip;
import com.byld.portfolio_api.repository.SipRepository;

@Component
public class SipScheduler {

    private final SipRepository sipRepository;
    private final PortfolioService portfolioService;

    public SipScheduler(SipRepository sipRepository, PortfolioService portfolioService) {
        this.sipRepository = sipRepository;
        this.portfolioService = portfolioService;
    }

    @Scheduled(fixedRate = 60000) 
    public void runSip() {

        List<Sip> sips = sipRepository.findAll();

        for (Sip sip : sips) {

            BigDecimal price = getPrice(sip.getSymbol());

            BigDecimal quantity = sip.getAmount()
                    .divide(price, 4, RoundingMode.HALF_UP);

            portfolioService.buy(
                    sip.getPortfolioId(),
                    sip.getSymbol(),
                    quantity,
                    price
            );

            System.out.println("SIP executed for: " + sip.getSymbol());
        }
    }

    
    private BigDecimal getPrice(String symbol) {
        System.out.println("Fetching price for: " + symbol);
        return new BigDecimal("100"); 
    }
}