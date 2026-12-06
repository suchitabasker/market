package com.market.datacollector.nse.response.model;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class OptionCallData {
	private Integer optionType;
	private Integer strikePrice;
	private String expiryDate;
	private String underlying;
	private String identifier;
	private BigDecimal openInterest;
	private BigDecimal changeinOpenInterest;
	private BigDecimal pchangeinOpenInterest;
	private BigDecimal totalTradedVolume;
	private BigDecimal impliedVolatility;
	private BigDecimal lastPrice;
	private BigDecimal change;
	private BigDecimal pChange;
	private BigDecimal totalBuyQuantity;
	private BigDecimal totalSellQuantity;
	private BigDecimal bidQty;
	private BigDecimal bidPrice;
	private BigDecimal askQty;
	private BigDecimal askPrice;
	private BigDecimal underlyingValue;
	private BigDecimal totOI;
	private BigDecimal totVol;
}
