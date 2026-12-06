package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "expiry_dates")
public class ExpiryDateEntity {

	@Id
	@SequenceGenerator(name = "expiry_dates_seq", sequenceName = "expiry_dates_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "expiry_dates_seq")
	private Long id;

	@Column(name = "expiry_date")
	private LocalDate expiryDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

}
