package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.StringJoiner;

@Entity
@Table(name = "option_historical_data")
@Builder
public class OptionHistoricalDataEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sId;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "option_index_master_data_id", referencedColumnName = "id")
    private OptionIndexMasterDataEntity optionIndexMasterData;

    @Column(name = "identifier")
    private String identifier;
    @Column(name = "open_interest")
    private BigDecimal openInterest;
    @Column(name = "changein_open_interest")
    private BigDecimal changeinOpenInterest;
    @Column(name = "percentage_changein_open_interest")
    private BigDecimal pchangeinOpenInterest;
    @Column(name = "total_traded_volume")
    private BigDecimal totalTradedVolume;
    @Column(name = "implied_volatility")
    private BigDecimal impliedVolatility;
    @Column(name = "last_price")
    private BigDecimal lastPrice;
    @Column(name = "change")
    private BigDecimal change;
    @Column(name = "percentage_change")
    private BigDecimal pChange;
    @Column(name = "total_buy_quantity")
    private BigDecimal totalBuyQuantity;
    @Column(name = "total_sell_quantity")
    private BigDecimal totalSellQuantity;
    @Column(name = "bid_quantity")
    private BigDecimal bidQty;
    @Column(name = "bid_price")
    private BigDecimal bidPrice;
    @Column(name = "ask_quantity")
    private BigDecimal askQty;
    @Column(name = "ask_price")
    private BigDecimal askPrice;
    @Column(name = "underlying_value")
    private BigDecimal underlyingValue;
    @Column(name = "date")
    private LocalDate date;
    @Column(name = "time")
    private LocalTime time;

    public OptionIndexMasterDataEntity getOptionIndexMasterData() {
        return optionIndexMasterData;
    }

    public Long getsId() {
        return sId;
    }

    public void setsId(Long sId) {
        this.sId = sId;
    }

    public void setOptionIndexMasterData(OptionIndexMasterDataEntity optionIndexMasterData) {
        this.optionIndexMasterData = optionIndexMasterData;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public BigDecimal getOpenInterest() {
        return openInterest;
    }

    public void setOpenInterest(BigDecimal openInterest) {
        this.openInterest = openInterest;
    }

    public BigDecimal getChangeinOpenInterest() {
        return changeinOpenInterest;
    }

    public void setChangeinOpenInterest(BigDecimal changeinOpenInterest) {
        this.changeinOpenInterest = changeinOpenInterest;
    }

    public BigDecimal getPchangeinOpenInterest() {
        return pchangeinOpenInterest;
    }

    public void setPchangeinOpenInterest(BigDecimal pchangeinOpenInterest) {
        this.pchangeinOpenInterest = pchangeinOpenInterest;
    }

    public BigDecimal getTotalTradedVolume() {
        return totalTradedVolume;
    }

    public void setTotalTradedVolume(BigDecimal totalTradedVolume) {
        this.totalTradedVolume = totalTradedVolume;
    }

    public BigDecimal getImpliedVolatility() {
        return impliedVolatility;
    }

    public void setImpliedVolatility(BigDecimal impliedVolatility) {
        this.impliedVolatility = impliedVolatility;
    }

    public BigDecimal getLastPrice() {
        return lastPrice;
    }

    public void setLastPrice(BigDecimal lastPrice) {
        this.lastPrice = lastPrice;
    }

    public BigDecimal getChange() {
        return change;
    }

    public void setChange(BigDecimal change) {
        this.change = change;
    }

    public BigDecimal getpChange() {
        return pChange;
    }

    public void setpChange(BigDecimal pChange) {
        this.pChange = pChange;
    }

    public BigDecimal getTotalBuyQuantity() {
        return totalBuyQuantity;
    }

    public void setTotalBuyQuantity(BigDecimal totalBuyQuantity) {
        this.totalBuyQuantity = totalBuyQuantity;
    }

    public BigDecimal getTotalSellQuantity() {
        return totalSellQuantity;
    }

    public void setTotalSellQuantity(BigDecimal totalSellQuantity) {
        this.totalSellQuantity = totalSellQuantity;
    }

    public BigDecimal getBidQty() {
        return bidQty;
    }

    public void setBidQty(BigDecimal bidQty) {
        this.bidQty = bidQty;
    }

    public BigDecimal getBidPrice() {
        return bidPrice;
    }

    public void setBidPrice(BigDecimal bidPrice) {
        this.bidPrice = bidPrice;
    }

    public BigDecimal getAskQty() {
        return askQty;
    }

    public void setAskQty(BigDecimal askQty) {
        this.askQty = askQty;
    }

    public BigDecimal getAskPrice() {
        return askPrice;
    }

    public void setAskPrice(BigDecimal askPrice) {
        this.askPrice = askPrice;
    }

    public BigDecimal getUnderlyingValue() {
        return underlyingValue;
    }

    public void setUnderlyingValue(BigDecimal underlyingValue) {
        this.underlyingValue = underlyingValue;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", OptionIndexMasterDataEntity.class.getSimpleName() + "[", "]")
                .add("id=" + sId)
                .add("optionIndexMasterData=" + optionIndexMasterData)
                .add("identifier='" + identifier + "'")
                .add("openInterest=" + openInterest)
                .add("changeinOpenInterest=" + changeinOpenInterest)
                .add("pchangeinOpenInterest=" + pchangeinOpenInterest)
                .add("totalTradedVolume=" + totalTradedVolume)
                .add("impliedVolatility=" + impliedVolatility)
                .add("lastPrice=" + lastPrice)
                .add("change=" + change)
                .add("pChange=" + pChange)
                .add("totalBuyQuantity=" + totalBuyQuantity)
                .add("totalSellQuantity=" + totalSellQuantity)
                .add("bidQty=" + bidQty)
                .add("bidPrice=" + bidPrice)
                .add("askQty=" + askQty)
                .add("askPrice=" + askPrice)
                .add("underlyingValue=" + underlyingValue)
                .add("date=" + date)
                .add("time=" + time)
                .toString();
    }
}
