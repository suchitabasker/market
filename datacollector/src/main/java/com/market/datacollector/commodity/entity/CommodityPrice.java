package com.market.datacollector.commodity.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "commodity_prices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommodityPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String commodityName;

    private BigDecimal price;

    private BigDecimal priceChange;

    private BigDecimal priceChangePercentage;

    private BigDecimal highPrice;

    private BigDecimal lowPrice;

    private String marketStatus;

    private LocalDateTime lastUpdatedTime;

    @Builder.Default
    private LocalDateTime createdDate = LocalDateTime.now();
}