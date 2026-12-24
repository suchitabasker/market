package com.market.datacollector.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
public class OptionDataTrendDto {
    private LocalTime tradeTime;
    private Double pcr;
    private Double chgPcr;
    private Double callTotal;
    private Double putTotal;

}