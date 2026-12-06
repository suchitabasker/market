package com.market.datacollector.nse.response.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class Datum {
	public BigDecimal strikePrice;
	public String expiryDate;
	@JsonProperty("PE")
	public PE pE;
	@JsonProperty("CE")
	public CE cE;

}
