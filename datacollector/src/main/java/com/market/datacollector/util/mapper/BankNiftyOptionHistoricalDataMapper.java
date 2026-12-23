package com.market.datacollector.util.mapper;

import com.market.datacollector.nse.response.model.OptionCallData;
import com.market.datacollector.nse.response.model.OptionPutData;
import com.market.datacollector.util.AppConstants;
import com.market.datacollector.util.DateUtil;

import java.time.LocalDate;
import java.time.LocalTime;

public class BankNiftyOptionHistoricalDataMapper implements DataMapper<OptionCallData, com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity>{

    @Override
    public com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity toEntity(OptionCallData model) {
        return com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity.builder()
                .tradeDate(LocalDate.now())
                .tradeTime(LocalTime.now())
                .optionType(AppConstants.OPTION_TYPE_CALL)
                .bidPrice(model.getBidPrice())
                .askPrice(model.getAskPrice())
                .askQty(model.getAskQty())
                .bidQty(model.getBidQty())
                .change(model.getChange())
                .changeinOpenInterest(model.getChangeinOpenInterest())
                .expiryDate(model.getExpiryDate()==null ? DateUtil.getNiftyCurrentExpiryDate(): DateUtil.convertShortStringToLocalDate(model.getExpiryDate()))
                .lastPrice(model.getLastPrice())
                .identifier(model.getIdentifier())
                .impliedVolatility(model.getImpliedVolatility())
                .openInterest(model.getOpenInterest())
                .pChange(model.getPChange())
                .pchangeinOpenInterest(model.getPchangeinOpenInterest())
                .totalTradedVolume(model.getTotalTradedVolume())
                .totalBuyQuantity(model.getTotalBuyQuantity())
                .totalSellQuantity(model.getTotalSellQuantity())
                .underlyingValue(model.getUnderlyingValue())
                .build();
    }

    @Override
    public OptionPutData toModel(com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity entity) {
        return null;
    }
}
