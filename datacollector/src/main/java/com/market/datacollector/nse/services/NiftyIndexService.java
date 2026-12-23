package com.market.datacollector.nse.services;

import com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity;
import com.market.datacollector.nse.repository.services.BankNiftyOptionHistoricalDataRepository;
import com.market.datacollector.nse.response.NseIndexOptionResponse;
import com.market.datacollector.nse.response.model.OptionData;
import com.market.datacollector.trend.Trend;
import com.market.datacollector.util.AppConstants;
import com.market.datacollector.util.DateUtil;
import com.market.datacollector.util.mapper.BankNiftyOptionHistoricalDataMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class NiftyIndexService {

    BankNiftyOptionHistoricalDataRepository bankNiftyOptionHistoricalDataRepository;

    public NiftyIndexService(BankNiftyOptionHistoricalDataRepository bankNiftyOptionHistoricalDataRepository) {
        this.bankNiftyOptionHistoricalDataRepository = bankNiftyOptionHistoricalDataRepository;
    }

    public void processNiftyIndexData(NseIndexOptionResponse optionResponse) {
        log.info("Start of the processNiftyIndexData ");
        var uuid = UUID.randomUUID();

        List<OptionData> optionDatas = optionResponse.getRecords().getData();
        List<OptionData> data = optionDatas.stream().filter(optionData -> null != optionData.getOptionCallData())
                .collect(Collectors.toList());
        for (OptionData optionData : optionDatas) {
            if (null != optionData.getOptionCallData()) {
                com.market.datacollector.nse.repository.entity.BankNiftyOptionHistoricalDataEntity optionHistoricalData = new BankNiftyOptionHistoricalDataMapper().toEntity(optionData.getOptionCallData());
                optionHistoricalData.setOptionType(AppConstants.OPTION_TYPE_CALL);
                optionHistoricalData.setStrikePrice(optionData.getStrikePrice());
                optionHistoricalData.setUuid(uuid);
                bankNiftyOptionHistoricalDataRepository.save(optionHistoricalData);
            }
            if (null != optionData.getOptionPutData()) {
                BankNiftyOptionHistoricalDataEntity optionPutHistoricalData = new BankNiftyOptionHistoricalDataMapper().toEntity(optionData.getOptionPutData());
                optionPutHistoricalData.setOptionType(AppConstants.OPTION_TYPE_PUT);
                optionPutHistoricalData.setStrikePrice(optionData.getStrikePrice());
                //optionPutHistoricalData.setExpiryDate(DateUtil.convertShortStringToLocalDate(optionData.getOptionPutData().getExpiryDate()));
                //optionPutHistoricalData.setExpiryDate(DateUtil.convertStringToLocalDate(optionData.getExpiryDate()));
                optionPutHistoricalData.setUuid(uuid);
                bankNiftyOptionHistoricalDataRepository.save(optionPutHistoricalData);
            }
        }
        // Implement the logic to process Nifty index data here
        log.info("End of the processNiftyIndexData");
    }

    public Trend getNiftyIndexTrend() {
        log.info("Start of the getNiftyIndexTrend ");
        // Implement the logic to get Nifty index trend here
        log.info("End of the getNiftyIndexTrend");
        return Trend.NEUTRAL;
    }

}
