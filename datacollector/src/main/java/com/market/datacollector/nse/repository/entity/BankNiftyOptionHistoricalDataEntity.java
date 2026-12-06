package com.market.datacollector.nse.repository.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.StringJoiner;
import java.util.UUID;

@Entity
@Table(name = "bank_nifty_option_historical_data")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankNiftyOptionHistoricalDataEntity {

    @Id
    @SequenceGenerator(name = "bank_nifty_option_seq", sequenceName = "bank_nifty_option_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bank_nifty_option_seq")
    @Column(name = "sid")
    private Long sId;

    @Column(name = "option_type")
    private int optionType;
    @Column(name = "expiry_date")
    private LocalDate expiryDate;
    @Column(name = "strike_price")
    private BigDecimal strikePrice;
    @Column(name = "trade_date")
    private LocalDate tradeDate;
    @Column(name = "trade_time")
    private LocalTime tradeTime;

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

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Column(name = "uuid")
    private UUID uuid;

    public Long getsId() {
        return sId;
    }

    public void setsId(Long sId) {
        this.sId = sId;
    }

    public int getOptionType() {
        return optionType;
    }

    public void setOptionType(int optionType) {
        this.optionType = optionType;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public BigDecimal getStrikePrice() {
        return strikePrice;
    }

    public void setStrikePrice(BigDecimal strikePrice) {
        this.strikePrice = strikePrice;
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

    @Override
    public String toString() {
        return new StringJoiner(", ", BankNiftyOptionHistoricalDataEntity.class.getSimpleName() + "[", "]")
                .add("sId=" + sId)
                .add("optionType=" + optionType)
                .add("expiryDate=" + expiryDate)
                .add("strikePrice=" + strikePrice)
                .add("tradeDate=" + tradeDate)
                .add("tradeTime=" + tradeTime)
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
                .toString();
    }
}
