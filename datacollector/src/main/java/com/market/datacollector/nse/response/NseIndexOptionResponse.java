package com.market.datacollector.nse.response;

import com.market.datacollector.nse.response.model.Filtered;
import com.market.datacollector.nse.response.model.Records;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class NseIndexOptionResponse {

	private Records records;
	private Filtered filtered;

}
