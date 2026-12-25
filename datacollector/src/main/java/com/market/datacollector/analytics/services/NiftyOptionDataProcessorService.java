package com.market.datacollector.analytics.services;

import com.market.datacollector.analytics.dto.OptionDataTrendDto;
import com.market.datacollector.analytics.repository.NiftyOptionRepository;
import com.market.datacollector.trend.Trend;
import com.market.datacollector.util.AppConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class NiftyOptionDataProcessorService {

    @Autowired
    private NiftyOptionRepository niftyOptionRepository;

    public Map<String, Trend> getOptionChangeTrend(LocalDate tradeDate) {
        List<OptionDataTrendDto> optionDataTrendList = getOptionDataTrend(tradeDate);
        return Map.of(
                AppConstants.TREND_CURRENT_OPTION_OI, processOptionDataTrend(optionDataTrendList),
                AppConstants.TREND_HISTORICAL_OPTION_CHANGE_OI, evaluatePcrTrend(optionDataTrendList)
        );
    }


    public Trend processOptionDataTrend(List<OptionDataTrendDto> optionDataTrendList) {


        if (optionDataTrendList.isEmpty()) {
            return Trend.NEUTRAL; // Default trend if no data is available
        }

        OptionDataTrendDto firstElement = optionDataTrendList.get(0);
        Double pcr = firstElement.getPcr();
        Double chgPcr = firstElement.getChgPcr();
        log.info("PCR: {}, ChgPCR: {}", pcr, chgPcr);

        if (pcr > 1.20 && chgPcr > 1.20) {
            return Trend.STRONG_BUY;
        } else if (pcr > 1.00 && chgPcr > 1.00) {
            return Trend.BUY;
        } else if (pcr < 1.00 && chgPcr > 1.00) {
            return Trend.NEUTRAL;
        } else if (pcr < 1.00 && chgPcr < 1.00) {
            return Trend.SELL;
        } else if (pcr < 0.80 && chgPcr < 0.80) {
            return Trend.STRONG_SELL;
        }

        return Trend.NEUTRAL; // Default trend if no condition matches
    }

    public Trend evaluatePcrTrend(List<OptionDataTrendDto> optionDataTrendList) {

        if (optionDataTrendList.size() < 10) {
            log.info("Not enough data to compare with the 10th last object.");
            return Trend.NEUTRAL; // Default trend if insufficient data
        }

        OptionDataTrendDto currentObject = optionDataTrendList.get(0); // Current object
        OptionDataTrendDto last10thObject = optionDataTrendList.get(9); // 10th last object
        log.info("Current Object: {}, Last 10th Object: {}", currentObject, last10thObject);

        Double currentPcr = currentObject.getPcr();
        Double last10thPcr = last10thObject.getPcr();

        log.info("Current PCR: {}, Last 10th PCR: {}", currentPcr, last10thPcr);
        double diff = Math.abs(currentPcr - last10thPcr);

        if (diff >= 0.10) {
            return Trend.STRONG_BUY;
        } else if (diff <= -0.10) {
            return Trend.STRONG_SELL;
        } else if (currentPcr < last10thPcr) {
            return Trend.SELL;
        } else {
            return Trend.BUY;
        }
    }


    private List<OptionDataTrendDto> getOptionDataTrend(LocalDate tradeDate) {
        return niftyOptionRepository.fetchOptionDataTrend(tradeDate);
    }

}
