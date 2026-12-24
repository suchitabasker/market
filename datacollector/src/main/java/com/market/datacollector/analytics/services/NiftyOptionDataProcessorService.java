package com.market.datacollector.analytics.services;

import com.market.datacollector.analytics.dto.OptionDataTrendDto;
import com.market.datacollector.analytics.repository.NiftyOptionRepository;
import com.market.datacollector.trend.Trend;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
public class NiftyOptionDataProcessorService {

    @Autowired
    private NiftyOptionRepository niftyOptionRepository;

    public Trend processOptionDataTrend(LocalDate tradeDate) {
        List<OptionDataTrendDto> optionDataTrendList = getOptionDataTrend(tradeDate);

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

    private List<OptionDataTrendDto> getOptionDataTrend(LocalDate tradeDate) {
        return niftyOptionRepository.fetchOptionDataTrend(tradeDate);
    }

}
