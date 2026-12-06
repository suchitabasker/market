package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "option_data_summary")
public class OptionDataSummaryEntity {

	@Id
	@SequenceGenerator(name = "option_data_summary_seq", sequenceName = "option_data_summary_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "option_data_summary_seq")
	@Column(name = "sid")
	private Long sId;

	@Column(name = "total_open_interest")
	private BigDecimal totalOpenInterest;

	@Column(name = "total_volume")
	private BigDecimal totalVolume;

	@ManyToOne
	@JoinColumn(name = "market_index_sid" , referencedColumnName = "sid")
	private MarketIndexEntity marketIndex;

	@Column(name = "trade_date")
	private LocalDate tradeDate;
	@Column(name = "trade_time")
	private LocalTime tradeTime;

	@Column(name = "option_type")
	private Integer optionType;

	@Column(name = "uuid")
	private UUID uuid;

	public Long getsId() {
		return sId;
	}

	public void setsId(Long sId) {
		this.sId = sId;
	}

	public BigDecimal getTotalOpenInterest() {
		return totalOpenInterest;
	}

	public void setTotalOpenInterest(BigDecimal totalOpenInterest) {
		this.totalOpenInterest = totalOpenInterest;
	}

	public BigDecimal getTotalVolume() {
		return totalVolume;
	}

	public void setTotalVolume(BigDecimal totalVolume) {
		this.totalVolume = totalVolume;
	}

	public MarketIndexEntity getMarketIndex() {
		return marketIndex;
	}

	public void setMarketIndex(MarketIndexEntity marketIndex) {
		this.marketIndex = marketIndex;
	}

	public LocalDate getTradeDate() {
		return tradeDate;
	}

	public void setTradeDate(LocalDate tradeDate) {
		this.tradeDate = tradeDate;
	}

	public LocalTime getTradeTime() {
		return tradeTime;
	}

	public void setTradeTime(LocalTime tradeTime) {
		this.tradeTime = tradeTime;
	}

	public Integer getOptionType() {
		return optionType;
	}

	public void setOptionType(Integer optionType) {
		this.optionType = optionType;
	}

	public UUID getUuid() {
		return uuid;
	}

	public void setUuid(UUID uuid) {
		this.uuid = uuid;
	}
}
