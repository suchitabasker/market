package com.market.datacollector.nse.response.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.ArrayList;

@Data
public class Filtered {
	@JsonProperty("data")
	public ArrayList<OptionData> optionData;
	@JsonProperty("CE")
	public OptionSummaryDetail optionCallData;
	@JsonProperty("PE")
	public OptionSummaryDetail optionPutData;
}