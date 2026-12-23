package com.market.datacollector.trend;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
public class OptionSumDto {
    private int callType;
    private int putType;
    private long callOi;
    private long putOi;
    private long diff;
    private BigDecimal putCallRatio;
    private LocalDate tradeDate;
    private LocalTime tradeTime;
    private LocalDateTime createdAt;
    private long totalCallChangeInOi;
    private long totalPutChangeInOi;
}