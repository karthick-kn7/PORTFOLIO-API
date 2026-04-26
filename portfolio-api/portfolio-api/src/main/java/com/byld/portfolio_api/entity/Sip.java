package com.byld.portfolio_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "sip")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sip {

    @Id
    private UUID id;

    @Column(name = "portfolio_id")
    private UUID portfolioId;

    private String symbol;
    private BigDecimal amount;
    private String cadence;

    @Column(name = "start_date")
    private LocalDate startDate;
}