package com.market.datacollector.util.mapper;

import com.market.datacollector.nse.repository.entity.MarketIndexHistoricalDataEntity;
import com.market.datacollector.nse.response.model.MarketIndexData;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.LocalDate;

@Component
public class MarketIndexHistoricalDataMapper implements DataMapper<MarketIndexData, MarketIndexHistoricalDataEntity> {
    @Override
    public MarketIndexHistoricalDataEntity toEntity(MarketIndexData model) {
        MarketIndexHistoricalDataEntity marketIndexEntity = new MarketIndexHistoricalDataEntity();
        marketIndexEntity.setAdvanced(model.getAdvances());
        marketIndexEntity.setDayHighValue(model.getHigh());
        marketIndexEntity.setDeclined(model.getDeclines());
        marketIndexEntity.setDividendYield(model.getDy());
        marketIndexEntity.setDayLowValue(model.getLow());
        marketIndexEntity.setOpenValue(model.getMyopen());
        marketIndexEntity.setPercentChange(model.getPercentChange());
        marketIndexEntity.setPreviousCloseValue(model.getPreviousClose());
        marketIndexEntity.setPriceToBook(model.getPb());
        marketIndexEntity.setPriceToEarning(model.getPe());
        marketIndexEntity.setTradeDate(LocalDate.now());
        marketIndexEntity.setTradeTime(new Timestamp(System.currentTimeMillis()));
        marketIndexEntity.setUnchanged(model.getUnchanged());
        marketIndexEntity.setVariation(model.getVariation());
        marketIndexEntity.setYearHighValue(model.getYearHigh());
        marketIndexEntity.setYearLowValue(model.getYearLow());
        marketIndexEntity.setCurrentValue(model.getLast());
        return marketIndexEntity;
    }

    @Override
    public MarketIndexData toModel(MarketIndexHistoricalDataEntity entity) {

        return new MarketIndexData();
    }
}
