package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "option_type")
public class OptionTypeEntity {

	@Id
	@SequenceGenerator(name = "webuser_idwebuser_seq", sequenceName = "option_type_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "webuser_idwebuser_seq")
	private Long id;

	@Column(name = "type")
	private String type;

	@Column(name = "description")
	private String description;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
