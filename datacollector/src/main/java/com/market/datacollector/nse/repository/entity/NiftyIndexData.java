package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "index_data")
public class NiftyIndexData {


    @Id
    @SequenceGenerator(name = "expiry_dates_seq", sequenceName = "expiry_dates_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "expiry_dates_seq")
    private Long id;

    @Column(name = "key_name")
    private String key;

    @Column(name = "index_name")
    private String index;

    @Column(name = "index_symbol")
    private String indexSymbol;

    private Double last;
    private Double variation;

    @Column(name = "percent_change")
    private Double percentChange;

    private Double open;
    private Double high;
    private Double low;

    @Column(name = "previous_close")
    private Double previousClose;

    @Column(name = "year_high")
    private Double yearHigh;

    @Column(name = "year_low")
    private Double yearLow;

    @Column(name = "indicative_close")
    private Double indicativeClose;

    private Double pe;
    private Double pb;
    private Double dy;

    private Integer declines;
    private Integer advances;
    private Integer unchanged;

    @Column(name = "per_change_365d")
    private Double perChange365d;

    @Column(name = "per_change_30d")
    private Double perChange30d;

    @Column(name = "date_365d_ago")
    private LocalDate date365dAgo;

    @Column(name = "date_30d_ago")
    private LocalDate date30dAgo;

    @Column(name = "previous_day")
    private LocalDate previousDay;

    @Column(name = "one_week_ago")
    private LocalDate oneWeekAgo;

    @Column(name = "one_month_ago_val")
    private Double oneMonthAgoVal;

    @Column(name = "one_week_ago_val")
    private Double oneWeekAgoVal;

    @Column(name = "one_year_ago_val")
    private Double oneYearAgoVal;

    @Column(name = "previous_day_val")
    private Double previousDayVal;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "trade_date")
    private LocalDate tradeDate;
    @Column(name = "trade_time")
    private LocalTime tradeTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getIndexSymbol() {
        return indexSymbol;
    }

    public void setIndexSymbol(String indexSymbol) {
        this.indexSymbol = indexSymbol;
    }

    public Double getLast() {
        return last;
    }

    public void setLast(Double last) {
        this.last = last;
    }

    public Double getVariation() {
        return variation;
    }

    public void setVariation(Double variation) {
        this.variation = variation;
    }

    public Double getPercentChange() {
        return percentChange;
    }

    public void setPercentChange(Double percentChange) {
        this.percentChange = percentChange;
    }

    public Double getOpen() {
        return open;
    }

    public void setOpen(Double open) {
        this.open = open;
    }

    public Double getHigh() {
        return high;
    }

    public void setHigh(Double high) {
        this.high = high;
    }

    public Double getLow() {
        return low;
    }

    public void setLow(Double low) {
        this.low = low;
    }

    public Double getPreviousClose() {
        return previousClose;
    }

    public void setPreviousClose(Double previousClose) {
        this.previousClose = previousClose;
    }

    public Double getYearHigh() {
        return yearHigh;
    }

    public void setYearHigh(Double yearHigh) {
        this.yearHigh = yearHigh;
    }

    public Double getYearLow() {
        return yearLow;
    }

    public void setYearLow(Double yearLow) {
        this.yearLow = yearLow;
    }

    public Double getIndicativeClose() {
        return indicativeClose;
    }

    public void setIndicativeClose(Double indicativeClose) {
        this.indicativeClose = indicativeClose;
    }

    public Double getPe() {
        return pe;
    }

    public void setPe(Double pe) {
        this.pe = pe;
    }

    public Double getPb() {
        return pb;
    }

    public void setPb(Double pb) {
        this.pb = pb;
    }

    public Double getDy() {
        return dy;
    }

    public void setDy(Double dy) {
        this.dy = dy;
    }

    public Integer getDeclines() {
        return declines;
    }

    public void setDeclines(Integer declines) {
        this.declines = declines;
    }

    public Integer getAdvances() {
        return advances;
    }

    public void setAdvances(Integer advances) {
        this.advances = advances;
    }

    public Integer getUnchanged() {
        return unchanged;
    }

    public void setUnchanged(Integer unchanged) {
        this.unchanged = unchanged;
    }

    public Double getPerChange365d() {
        return perChange365d;
    }

    public void setPerChange365d(Double perChange365d) {
        this.perChange365d = perChange365d;
    }

    public Double getPerChange30d() {
        return perChange30d;
    }

    public void setPerChange30d(Double perChange30d) {
        this.perChange30d = perChange30d;
    }

    public LocalDate getDate365dAgo() {
        return date365dAgo;
    }

    public void setDate365dAgo(LocalDate date365dAgo) {
        this.date365dAgo = date365dAgo;
    }

    public LocalDate getDate30dAgo() {
        return date30dAgo;
    }

    public void setDate30dAgo(LocalDate date30dAgo) {
        this.date30dAgo = date30dAgo;
    }

    public LocalDate getPreviousDay() {
        return previousDay;
    }

    public void setPreviousDay(LocalDate previousDay) {
        this.previousDay = previousDay;
    }

    public LocalDate getOneWeekAgo() {
        return oneWeekAgo;
    }

    public void setOneWeekAgo(LocalDate oneWeekAgo) {
        this.oneWeekAgo = oneWeekAgo;
    }

    public Double getOneMonthAgoVal() {
        return oneMonthAgoVal;
    }

    public void setOneMonthAgoVal(Double oneMonthAgoVal) {
        this.oneMonthAgoVal = oneMonthAgoVal;
    }

    public Double getOneWeekAgoVal() {
        return oneWeekAgoVal;
    }

    public void setOneWeekAgoVal(Double oneWeekAgoVal) {
        this.oneWeekAgoVal = oneWeekAgoVal;
    }

    public Double getOneYearAgoVal() {
        return oneYearAgoVal;
    }

    public void setOneYearAgoVal(Double oneYearAgoVal) {
        this.oneYearAgoVal = oneYearAgoVal;
    }

    public Double getPreviousDayVal() {
        return previousDayVal;
    }

    public void setPreviousDayVal(Double previousDayVal) {
        this.previousDayVal = previousDayVal;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }

    public LocalTime getTradeTime() {
        return tradeTime;
    }

    public void setTradeTime(LocalTime tradeTime) {
        this.tradeTime = tradeTime;
    }
}
