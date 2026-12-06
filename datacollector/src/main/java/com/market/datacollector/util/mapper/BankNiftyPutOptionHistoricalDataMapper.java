package com.market.datacollector.util.mapper;


import com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity;
import com.market.datacollector.nse.response.model.OptionPutData;
import com.market.datacollector.util.AppConstants;
import com.market.datacollector.util.DateUtil;

import java.time.LocalDate;
import java.time.LocalTime;

public class BankNiftyPutOptionHistoricalDataMapper implements DataMapper<OptionPutData, BankNiftyOptionHistoricalDataEntity>{

    @Override
    public BankNiftyOptionHistoricalDataEntity toEntity(OptionPutData model) {
        BankNiftyOptionHistoricalDataEntity optionHistoricalData = BankNiftyOptionHistoricalDataEntity.builder()
                .tradeDate(LocalDate.now())
                .tradeTime(LocalTime.now())
                .optionType(AppConstants.OPTION_TYPE_PUT)
                .bidPrice(model.getBidPrice())
                .askPrice(model.getAskPrice())
                .askQty(model.getAskQty())
                .bidQty(model.getBidQty())
                .change(model.getChange())
                .changeinOpenInterest(model.getChangeinOpenInterest())
                .expiryDate(DateUtil.convertStringToLocalDate(model.getExpiryDate()))
                .lastPrice(model.getLastPrice())
                .identifier(model.getIdentifier())
                .impliedVolatility(model.getImpliedVolatility())
                .openInterest(model.getOpenInterest())
                .pChange(model.getPChange())
                .totalTradedVolume(model.getTotalTradedVolume())
                .totalBuyQuantity(model.getTotalBuyQuantity())
                .totalSellQuantity(model.getTotalSellQuantity())
                .build();

        return optionHistoricalData;
    }

    @Override
    public OptionPutData toModel(com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity entity) {
        return null;
    }
}
