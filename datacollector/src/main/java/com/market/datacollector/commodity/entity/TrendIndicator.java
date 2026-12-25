package com.market.datacollector.commodity.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "trend_indicator")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrendIndicator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String investorTrend;
    private String commodityTrend;
    private String globalMarketTrend;
    private String optionTrend;
    private String currentOptionTrend;
    private String optionChangeTrend;
    private String overallTrend;

    @Builder.Default
    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}