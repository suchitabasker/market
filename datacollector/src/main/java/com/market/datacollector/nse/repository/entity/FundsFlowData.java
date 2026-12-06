package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "funds_flow_data")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FundsFlowData {

    @Id
    @SequenceGenerator(name = "funds_flow_data_seq", sequenceName = "funds_flow_data_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "funds_flow_data_seq")
    @Column(name = "sid", nullable = false)
    private Long sid;

    @Column(name = "uuid", nullable = false)
    private UUID uuid;

    @Column(name = "created_at", nullable = false)
    private LocalTime createdAt;

    @Column(name = "trade_date", nullable = false)
    private LocalDate tradeDate;

    @Column(name = "type", nullable = false)
    private Integer type;

    @Column(name = "gross_buy", nullable = false, precision = 12, scale = 2)
    private BigDecimal grossBuy;

    @Column(name = "gross_sell", nullable = false, precision = 12, scale = 2)
    private BigDecimal grossSell;

    @Column(name = "net_value", nullable = false, precision = 12, scale = 2)
    private BigDecimal netValue;

    public Long getSid() {
        return sid;
    }

    public void setSid(Long sid) {
        this.sid = sid;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public LocalTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalTime createdAt) {
        this.createdAt = LocalTime.now();
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public BigDecimal getGrossBuy() {
        return grossBuy;
    }

    public void setGrossBuy(BigDecimal grossBuy) {
        this.grossBuy = grossBuy;
    }

    public BigDecimal getGrossSell() {
        return grossSell;
    }

    public void setGrossSell(BigDecimal grossSell) {
        this.grossSell = grossSell;
    }

    public BigDecimal getNetValue() {
        return netValue;
    }

    public void setNetValue(BigDecimal netValue) {
        this.netValue = netValue;
    }
}