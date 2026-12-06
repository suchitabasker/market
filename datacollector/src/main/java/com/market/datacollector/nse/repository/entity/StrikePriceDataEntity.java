package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "strike_price_data")
public class StrikePriceDataEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "type")
	private char type;

	@Column(name = "underlying")
	private String underlying;

	@Column(name = "identifier")
	private String identifier;

	@Column(name = "open_interest")
	private BigDecimal openInterest;

	@Column(name = "change_in_open_interest")
	private BigDecimal changeInOpenInterest;

	@Column(name = "pchange_in_open_interest")
	private BigDecimal pchangeInOpenInterest;

	@Column(name = "total_traded_volume")
	private BigDecimal totalTradedVolume;

	@Column(name = "implied_volatility")
	private BigDecimal impliedVolatility;

	@Column(name = "last_price")
	private BigDecimal lastPrice;

	@Column(name = "change")
	private BigDecimal change;

	@Column(name = "p_change")
	private BigDecimal percentageChange;

	@Column(name = "total_buy_quantity")
	private BigDecimal totalBuyQuantity;

	@Column(name = "total_sell_quantity")
	private BigDecimal totalSellQuantity;

	@Column(name = "bid_qty")
	private BigDecimal bidQty;

	@Column(name = "bid_price")
	private BigDecimal bidPrice;
	@Column(name = "ask_qty")
	private BigDecimal askQty;
	@Column(name = "ask_price")
	private BigDecimal askPrice;
	@Column(name = "underlying_value")
	private BigDecimal underlyingValue;
	@Column(name = "tot_oi")
	private BigDecimal totalOpenInerest;

	@Column(name = "tot_vol")
	private BigDecimal totalVolume;

}
