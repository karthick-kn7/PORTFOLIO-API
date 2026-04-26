package com.byld.portfolio_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateSipRequest {
    private String symbol;
    private BigDecimal amount;
    private String cadence;
    private LocalDate startDate;

    public String getSymbol() { return symbol; }
    public BigDecimal getAmount() { return amount; }
    public String getCadence() { return cadence; }
    public LocalDate getStartDate() { return startDate; }
}
