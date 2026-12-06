package com.market.datacollector.fii.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fii_dii_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FiiDiiDataEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private String category;

    private BigDecimal buyValue;

    private BigDecimal sellValue;

    private BigDecimal netValue;
}