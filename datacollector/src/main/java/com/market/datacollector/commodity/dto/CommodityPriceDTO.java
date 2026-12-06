package com.market.datacollector.commodity.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CommodityPriceDTO {
    private String commodityName;
    private BigDecimal price;
    private String currency;
    private String lastUpdatedTime;
}