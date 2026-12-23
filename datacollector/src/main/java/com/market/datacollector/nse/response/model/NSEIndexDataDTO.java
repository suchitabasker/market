package com.market.datacollector.nse.response.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class NSEIndexDataDTO {
    private String indexName;
    private BigDecimal open;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal last;
    private BigDecimal previousClose;
    private BigDecimal percChange;
    private BigDecimal yearHigh;
    private BigDecimal yearLow;
    private String timeVal;
    private String constituents;
    private BigDecimal indicativeClose;
    private BigDecimal icChange;
    private BigDecimal icPerChange;
    private String isConstituents;
    private BigDecimal indicativeCASValue;
    private BigDecimal iicChange;
    private BigDecimal iicPerChange;
    private Boolean casStatus;
    private String indStatus;
}