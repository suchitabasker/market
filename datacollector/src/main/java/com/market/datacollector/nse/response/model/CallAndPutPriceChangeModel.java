package com.market.datacollector.nse.response.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CallAndPutPriceChangeModel {

    private String uuid;
    private String tradeTime;
    private BigDecimal strikePrice;
    private BigDecimal callPriceChange;
    private BigDecimal putPriceChange;
}
