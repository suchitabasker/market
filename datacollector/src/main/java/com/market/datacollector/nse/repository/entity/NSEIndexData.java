package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "nse_index_data")
public class NSEIndexData {

    @Id
    @SequenceGenerator(name = "nse_index_data_seq", sequenceName = "nse_index_data_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nse_index_data_seq")
    @Column(name = "sid")
    private Long sId;

    private String indexName; // Assuming indexName is unique and can be used as the primary key
    @Column(name = "trade_date")
    private LocalDate tradeDate;
    @Column(name = "trade_time")
    private LocalTime tradeTime;

    private BigDecimal open;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal last;
    private BigDecimal previousClose;
    private BigDecimal percChange;
    private BigDecimal yearHigh;
    private BigDecimal yearLow;
    private LocalDateTime timeVal;
    private String constituents;
    private BigDecimal indicativeClose;
    private BigDecimal icChange;
    private BigDecimal icPerChange;
    private String isConstituents;

    @Column(name = "indicative_cas_value")
    private BigDecimal indicativeCASValue;
    private BigDecimal iicChange;
    private BigDecimal iicPerChange;
    private Boolean casStatus;
    private String indStatus;

    @Column(name = "uuid")
    private UUID uuid;

    @Column(name = "created_time", nullable = false, updatable = false)
    private LocalDateTime createdTime;

    @PrePersist
    protected void onCreate() {
        this.createdTime = LocalDateTime.now();
        this.tradeDate = LocalDate.now();
        this.tradeTime = LocalTime.now().withSecond(0).withNano(0); // Set time to hh:mm
    }

}
