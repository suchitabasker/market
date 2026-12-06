package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "market_investment_summary")
public class MarketInvestmentSummaryEntity {

	@Id
	@SequenceGenerator(name = "market_investment_summary_seq", sequenceName = "market_investment_summary_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "market_investment_summary_seq")
	@Column(name = "sid")
	private Long id;
	@Column(name = "uuid")
	private UUID uuid;
	@Column(name = "category")
	private String category;
	@Column(name = "trade_date")
	private LocalDate tradeDate;
	@Column(name = "buy_value")
	private BigDecimal buyValue;
	@Column(name = "sell_value")
	private BigDecimal sellValue;
	@Column(name = "net_value")
	private BigDecimal netValue;

	@Column(name = "trade_time")
	private LocalTime tradeTime;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UUID getUuid() {
		return uuid;
	}

	public void setUuid(UUID uuid) {
		this.uuid = uuid;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public LocalDate getTradeDate() {
		return tradeDate;
	}

	public void setTradeDate(LocalDate tradeDate) {
		this.tradeDate = tradeDate;
	}

	public BigDecimal getBuyValue() {
		return buyValue;
	}

	public void setBuyValue(BigDecimal buyValue) {
		this.buyValue = buyValue;
	}

	public BigDecimal getSellValue() {
		return sellValue;
	}

	public void setSellValue(BigDecimal sellValue) {
		this.sellValue = sellValue;
	}

	public LocalTime getTradeTime() {
		return tradeTime;
	}

	public void setTradeTime(LocalTime tradeTime) {
		this.tradeTime = tradeTime;
	}

	public BigDecimal getNetValue() {
		return netValue;
	}

	public void setNetValue(BigDecimal netValue) {
		this.netValue = netValue;
	}
}
