package com.byld.portfolio_api.dto;

import java.math.BigDecimal;

public class BuyRequest {

    private String symbol;
    private BigDecimal quantity;
    private BigDecimal price;

    public String getSymbol() { return symbol; }
    public BigDecimal getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }

    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public void setPrice(BigDecimal price) { this.price = price; }
} 
	
