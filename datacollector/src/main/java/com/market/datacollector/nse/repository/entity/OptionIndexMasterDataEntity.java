package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Option_index_master_data")
public class OptionIndexMasterDataEntity {

	@Id
	@SequenceGenerator(name = "webuser_idwebuser_seq", sequenceName = "Option_index_master_data_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "webuser_idwebuser_seq")
	private Long id;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "expiry_date_id", referencedColumnName = "id")
	private ExpiryDateEntity expiryDate;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "strike_price_id", referencedColumnName = "id")
	private StrikePriceEntity strikePrice;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "option_type_id", referencedColumnName = "id")
	private OptionTypeEntity optionType;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "market_index_id", referencedColumnName = "sid")
	private MarketIndexEntity marketIndex;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ExpiryDateEntity getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(ExpiryDateEntity expiryDate) {
		this.expiryDate = expiryDate;
	}

	public StrikePriceEntity getStrikePrice() {
		return strikePrice;
	}

	public void setStrikePrice(StrikePriceEntity strikePrice) {
		this.strikePrice = strikePrice;
	}

	public OptionTypeEntity getOptionType() {
		return optionType;
	}

	public void setOptionType(OptionTypeEntity optionTypeEntity) {
		this.optionType = optionTypeEntity;
	}

	public MarketIndexEntity getMarketIndex() {
		return marketIndex;
	}

	public void setMarketIndex(MarketIndexEntity marketIndex) {
		this.marketIndex = marketIndex;
	}
}
