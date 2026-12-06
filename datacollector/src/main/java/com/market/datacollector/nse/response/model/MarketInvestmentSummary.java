package com.market.datacollector.nse.response.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalTime;

@Setter
@Getter
@ToString
public class MarketInvestmentSummary {

    private String category;
    @JsonProperty("date")
    private String tradeDate;
    private BigDecimal buyValue;
    private BigDecimal sellValue;
    private LocalTime tradeTime;
    private BigDecimal netValue;
}
