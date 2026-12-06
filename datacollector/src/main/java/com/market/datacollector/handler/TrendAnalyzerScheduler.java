package com.market.datacollector.handler;

import com.market.datacollector.analytics.services.NiftyOptionDataProcessorService;
import com.market.datacollector.analytics.services.TrendDataUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class TrendAnalyzerScheduler {

    @Autowired
    NiftyOptionDataProcessorService niftyOptionDataProcessorService;

    @Scheduled(cron = "0 0/30 9-20 * * MON-SAT", zone = "Asia/Kolkata")
    public void analyzeTrend() {
        log.info("Start of the analyzeTrend process");
        List<NiftyOptionDataProcessorService.ProcessedOptionData> processedData = niftyOptionDataProcessorService.processOptionData();
        log.info("Processed option data size: {}", processedData.size());
        TrendDataUtil.TrendData lastTrendData = getLastTrendData();
        for (NiftyOptionDataProcessorService.ProcessedOptionData data : processedData) {
            log.info("Timestamp: {}, Call Value: {}, Put Value: {}, Nifty Value: {}", data.getTimestamp(), data.getCallValue(), data.getPutValue(), data.getNiftyValue());
            boolean isSellTrend = lastTrendData.getOilPrice().compareTo(BigDecimal.ZERO) > 0 && lastTrendData.getGiftNifty().compareTo(BigDecimal.ZERO) < 0;
            log.info("Last Trend Data - Oil Price: {}, Gift Nifty: {}, Is Sell Trend: {}", lastTrendData.getOilPrice(), lastTrendData.getGiftNifty(), isSellTrend);
            if (isSellTrend && data.getCallValue().compareTo(data.getPutValue()) > 0) {
                System.out.println("***********Trend is SELL. Action: BUY PUT at " + data.getTimestamp());
            }
        }
    }

    TrendDataUtil.TrendData getLastTrendData() {
        String filePath = "cookie/trend.csv";
        return TrendDataUtil.getLastTrendData(filePath);
    }
}


