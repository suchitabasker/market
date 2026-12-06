package com.market.datacollector.nse.response.model;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class OptionSummaryDetail {
	private Integer optionType;
	private BigDecimal totOI;
	private BigDecimal totVol;
}
