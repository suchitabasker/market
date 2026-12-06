package com.market.datacollector.util.mapper;

import com.market.datacollector.nse.repository.entity.OptionDataSummaryEntity;
import com.market.datacollector.nse.response.model.OptionSummaryDetail;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class OptionDataSummaryMapper implements DataMapper<OptionSummaryDetail, OptionDataSummaryEntity> {
    @Override
    public OptionDataSummaryEntity toEntity(OptionSummaryDetail model) {
        OptionDataSummaryEntity optionDataSummary = new OptionDataSummaryEntity();
        optionDataSummary.setTradeDate(LocalDate.now());
        optionDataSummary.setTradeTime(LocalTime.now());
        optionDataSummary.setTotalOpenInterest(model.getTotOI());
        optionDataSummary.setTotalVolume(model.getTotVol());
        return optionDataSummary;
    }

    @Override
    public OptionSummaryDetail toModel(OptionDataSummaryEntity entity) {
        return OptionSummaryDetail.builder().build();
    }
}
