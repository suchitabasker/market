package com.market.datacollector.nse.response.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@ToString
public class Records {
    private List<String> expiryDates;
    @JsonProperty("data")
    private List<OptionData> data;
    private String timestamp;
    private BigDecimal underlyingValue;
    private List<BigDecimal> strikePrices;
    @JsonProperty("index")
    private MarketIndexData marketIndexData;
}