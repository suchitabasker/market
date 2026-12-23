package com.market.datacollector.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OptionDataSummary {

    private String tradeType;
    private Integer optionType; // 1 for Call, 2 for Put
    private LocalDateTime tradeMinute;
    private BigDecimal totalOpenInterest;
    private BigDecimal niftyValue;
}