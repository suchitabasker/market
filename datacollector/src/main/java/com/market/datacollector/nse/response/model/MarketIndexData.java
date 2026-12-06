package com.market.datacollector.nse.response.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@JsonIgnoreProperties
public class MarketIndexData implements Serializable {

    private String key;
    private String index;
    private String indexSymbol;
    private BigDecimal last;
    private BigDecimal variation;
    private BigDecimal percentChange;
    @JsonProperty("open")
    private BigDecimal myopen;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal previousClose;
    private BigDecimal yearHigh;
    private BigDecimal yearLow;
    private BigDecimal pe;
    private BigDecimal pb;
    private BigDecimal dy;
    private Integer declines;
    private Integer advances;
    private Integer unchanged;
}