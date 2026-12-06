package com.market.datacollector.nse.response.model;

import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@NoArgsConstructor
public class OptionPutData extends OptionCallData {

    OptionPutData(Integer optionType, Integer strikePrice, String expiryDate, String underlying, String identifier, BigDecimal openInterest, BigDecimal changeinOpenInterest, BigDecimal pchangeinOpenInterest, BigDecimal totalTradedVolume, BigDecimal impliedVolatility, BigDecimal lastPrice, BigDecimal change, BigDecimal pChange, BigDecimal totalBuyQuantity, BigDecimal totalSellQuantity, BigDecimal bidQty, BigDecimal bidprice, BigDecimal askQty, BigDecimal askPrice, BigDecimal underlyingValue, BigDecimal totOI, BigDecimal totVol) {
        super(optionType, strikePrice, expiryDate, underlying, identifier, openInterest, changeinOpenInterest, pchangeinOpenInterest, totalTradedVolume, impliedVolatility, lastPrice, change, pChange, totalBuyQuantity, totalSellQuantity, bidQty, bidprice, askQty, askPrice, underlyingValue, totOI, totVol);
    }
}
