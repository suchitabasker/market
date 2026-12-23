package com.market.datacollector.globalmarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "global_indices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GlobalIndex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String indexName;

    private BigDecimal price;

    private BigDecimal change;

    private BigDecimal percentageChange;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal open;

    private LocalDateTime lastUpdatedTime;

    @Builder.Default
    private LocalDateTime createdDate = LocalDateTime.now();
}