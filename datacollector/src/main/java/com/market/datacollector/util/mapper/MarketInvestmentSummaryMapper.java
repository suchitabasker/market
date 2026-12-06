package com.market.datacollector.util.mapper;

import com.market.datacollector.nse.repository.entity.MarketInvestmentSummaryEntity;
import com.market.datacollector.nse.response.model.MarketInvestmentSummary;
import com.market.datacollector.util.DateUtil;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class MarketInvestmentSummaryMapper implements DataMapper<MarketInvestmentSummary, MarketInvestmentSummaryEntity> {

    @Override
    public MarketInvestmentSummaryEntity toEntity(MarketInvestmentSummary model) {
        MarketInvestmentSummaryEntity entity = new MarketInvestmentSummaryEntity();
        entity.setBuyValue(model.getBuyValue());
        entity.setCategory(model.getCategory());
        entity.setTradeTime(LocalTime.now());
        entity.setSellValue(model.getSellValue());
        entity.setNetValue(model.getNetValue());
        entity.setTradeDate(DateUtil.convertStringToLocalDate(model.getTradeDate()));
        return entity;
    }

    @Override
    public MarketInvestmentSummary toModel(MarketInvestmentSummaryEntity entity) {
        return null;
    }
}
