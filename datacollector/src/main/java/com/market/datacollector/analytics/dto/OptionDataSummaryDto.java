package com.market.datacollector.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
public class OptionDataSummaryDto {
    private int optionType; // 1 for Call, 2 for Put
    private long totalOpenInterest;
    private LocalDateTime tradeTimeMinute;
    private long totalChangeInOpenInterest; //

    public OptionDataSummaryDto(Integer optionType, Double totalOpenInterest, LocalTime tradeTimeMinute, Double totalChangeInOpenInterest) {
        this.optionType = optionType != null ? optionType : 0;
        this.totalOpenInterest = totalOpenInterest != null ? totalOpenInterest.longValue() : 0L;
        this.totalChangeInOpenInterest = totalChangeInOpenInterest != null ? totalChangeInOpenInterest.longValue() : 0L;
        this.tradeTimeMinute = tradeTimeMinute != null
                ? LocalDateTime.of(LocalDate.now(), tradeTimeMinute)
                : null;
    }
}