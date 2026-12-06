package com.market.datacollector.nse.response.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OptionData {
	private BigDecimal strikePrice;
	private String expiryDate;
	@JsonProperty("PE")
	private OptionPutData optionPutData;
	@JsonProperty("CE")
	private OptionCallData optionCallData;

}
