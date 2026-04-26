package com.byld.portfolio_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreatePortfolioRequest {

    @NotBlank
    private String clientName;

    @NotBlank
    private String riskProfile;
}