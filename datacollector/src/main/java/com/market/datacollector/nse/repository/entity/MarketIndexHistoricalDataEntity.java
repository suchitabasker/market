package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "market_index_history_data")
public class MarketIndexHistoricalDataEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "unique_sequence_generator")
    @SequenceGenerator(name = "unique_sequence_generator", sequenceName = "market_index_history_data_seq", allocationSize = 1)
    @Column(name = "sid")
    private Long sId;

    @ManyToOne
    @JoinColumn(name = "market_index_sid" , referencedColumnName = "sid")
    private MarketIndexEntity marketIndex;
    @Column(name = "trade_date")
    private LocalDate tradeDate;
    @Column(name = "trade_time")
    private Timestamp tradeTime;
    @Column(name = "previous_close_value")
    private BigDecimal previousCloseValue;
    @Column(name = "variation")
    private BigDecimal variation;
    @Column(name = "percent_change")
    private BigDecimal percentChange;
    @Column(name = "open_value")
    private BigDecimal openValue;
    @Column(name = "current_value")
    private BigDecimal currentValue;
    @Column(name = "day_high_value")
    private BigDecimal dayHighValue;
    @Column(name = "day_low_value")
    private BigDecimal dayLowValue;
    @Column(name = "year_high_value")
    private BigDecimal yearHighValue;
    @Column(name = "year_low_value")
    private BigDecimal yearLowValue;
    @Column(name = "price_to_earning")
    private BigDecimal priceToEarning;
    @Column(name = "price_to_book")
    private BigDecimal priceToBook;
    @Column(name = "dividend_yield")
    private BigDecimal dividendYield;
    @Column(name = "declined")
    private Integer declined;
    @Column(name = "advanced")
    private Integer advanced;
    @Column(name = "unchanged")
    private Integer unchanged;

    @Column(name = "uuid")
    private UUID uuid;

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public BigDecimal getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(BigDecimal currentValue) {
        this.currentValue = currentValue;
    }

    public Long getsId() {
        return sId;
    }

    public void setsId(Long sId) {
        this.sId = sId;
    }

    public MarketIndexEntity getMarketIndex() {
        return marketIndex;
    }

    public void setMarketIndex(MarketIndexEntity marketIndex) {
        this.marketIndex = marketIndex;
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }

    public Timestamp getTradeTime() {
        return tradeTime;
    }

    public void setTradeTime(Timestamp tradeTime) {
        this.tradeTime = tradeTime;
    }

    public BigDecimal getPreviousCloseValue() {
        return previousCloseValue;
    }

    public void setPreviousCloseValue(BigDecimal previousCloseValue) {
        this.previousCloseValue = previousCloseValue;
    }

    public BigDecimal getVariation() {
        return variation;
    }

    public void setVariation(BigDecimal variation) {
        this.variation = variation;
    }

    public BigDecimal getPercentChange() {
        return percentChange;
    }

    public void setPercentChange(BigDecimal percentChange) {
        this.percentChange = percentChange;
    }

    public BigDecimal getOpenValue() {
        return openValue;
    }

    public void setOpenValue(BigDecimal openValue) {
        this.openValue = openValue;
    }

    public BigDecimal getDayHighValue() {
        return dayHighValue;
    }

    public void setDayHighValue(BigDecimal dayHighValue) {
        this.dayHighValue = dayHighValue;
    }

    public BigDecimal getDayLowValue() {
        return dayLowValue;
    }

    public void setDayLowValue(BigDecimal dayLowValue) {
        this.dayLowValue = dayLowValue;
    }

    public BigDecimal getYearHighValue() {
        return yearHighValue;
    }

    public void setYearHighValue(BigDecimal yearHighValue) {
        this.yearHighValue = yearHighValue;
    }

    public BigDecimal getYearLowValue() {
        return yearLowValue;
    }

    public void setYearLowValue(BigDecimal yearLowValue) {
        this.yearLowValue = yearLowValue;
    }

    public BigDecimal getPriceToEarning() {
        return priceToEarning;
    }

    public void setPriceToEarning(BigDecimal priceToEarning) {
        this.priceToEarning = priceToEarning;
    }

    public BigDecimal getPriceToBook() {
        return priceToBook;
    }

    public void setPriceToBook(BigDecimal priceToBook) {
        this.priceToBook = priceToBook;
    }

    public BigDecimal getDividendYield() {
        return dividendYield;
    }

    public void setDividendYield(BigDecimal dividendYield) {
        this.dividendYield = dividendYield;
    }

    public Integer getDeclined() {
        return declined;
    }

    public void setDeclined(Integer declined) {
        this.declined = declined;
    }

    public Integer getAdvanced() {
        return advanced;
    }

    public void setAdvanced(Integer advanced) {
        this.advanced = advanced;
    }

    public Integer getUnchanged() {
        return unchanged;
    }

    public void setUnchanged(Integer unchanged) {
        this.unchanged = unchanged;
    }
}
