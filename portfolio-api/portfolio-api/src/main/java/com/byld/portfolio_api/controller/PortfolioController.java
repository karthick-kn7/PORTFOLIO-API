package com.byld.portfolio_api.controller;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.byld.portfolio_api.dto.BuyRequest;
import com.byld.portfolio_api.dto.CreatePortfolioRequest;
import com.byld.portfolio_api.dto.CreateSipRequest;
import com.byld.portfolio_api.entity.Holding;
import com.byld.portfolio_api.entity.Portfolio;
import com.byld.portfolio_api.entity.Sip;
import com.byld.portfolio_api.service.PortfolioService;

@RestController
@RequestMapping("/v1/portfolios")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Portfolio> create(@RequestBody CreatePortfolioRequest request) {

        Portfolio portfolio = service.create(
                request.getClientName(),
                request.getRiskProfile()
        );

        return ResponseEntity.status(201).body(portfolio);
    }
    @GetMapping("/{id}")

public ResponseEntity<Portfolio> getById(@PathVariable UUID id) {
    Portfolio portfolio = service.getById(id);
    return ResponseEntity.ok(portfolio);
}
@PostMapping("/{id}/transactions/buy")
public ResponseEntity<Holding> buy(
        @PathVariable UUID id,
        @RequestBody BuyRequest request) {

    Holding holding = service.buy(
            id,
            request.getSymbol(),
            request.getQuantity(),
            request.getPrice()
    );

    return ResponseEntity.status(201).body(holding);
}


@PostMapping("/{id}/transactions/sell")
public ResponseEntity<Holding> sell(
        @PathVariable UUID id,
        @RequestBody BuyRequest request) {

    Holding holding = service.sell(
            id,
            request.getSymbol(),
            request.getQuantity()
    );

    return ResponseEntity.ok(holding);
}

@PostMapping("/{id}/sips")
public ResponseEntity<Sip> createSip(@PathVariable UUID id,
                                     @RequestBody CreateSipRequest request) {

    Sip sip = service.createSip(
            id,
            request.getSymbol(),
            request.getAmount(),
            request.getCadence(),
            request.getStartDate()
    );

    return ResponseEntity.status(201).body(sip);
}
}