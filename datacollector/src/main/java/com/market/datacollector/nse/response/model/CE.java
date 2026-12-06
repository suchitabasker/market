package com.market.datacollector.nse.response.model;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@Setter
@Getter
@ToString
public class CE {
	public int strikePrice;
	public String expiryDate;
	public String underlying;
	public String identifier;
	public BigDecimal openInterest;
	public BigDecimal changeinOpenInterest;
	public BigDecimal pchangeinOpenInterest;
	public BigDecimal totalTradedVolume;
	public BigDecimal impliedVolatility;
	public BigDecimal lastPrice;
	public BigDecimal change;
	public BigDecimal pChange;
	public BigDecimal totalBuyQuantity;
	public BigDecimal totalSellQuantity;
	public BigDecimal bidQty;
	public BigDecimal bidprice;
	public BigDecimal askQty;
	public BigDecimal askPrice;
	public BigDecimal underlyingValue;
	public BigDecimal totOI;
	public BigDecimal totVol;
}
