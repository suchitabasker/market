package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table (name = "strike_price")
public class StrikePriceEntity {

	@Id
	@SequenceGenerator(name = "strike_price_gen", sequenceName = "strike_price_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "strike_price_gen")
	private Long id;

	@Column(name = "strike_price_value")
	private BigDecimal price;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
}
