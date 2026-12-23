package com.market.datacollector.handler;

import com.market.datacollector.analytics.services.NiftyOptionDataProcessorService;
import com.market.datacollector.trend.TrendService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TrendAnalyzerScheduler {

    @Autowired
    NiftyOptionDataProcessorService niftyOptionDataProcessorService;

    @Autowired
    TrendService trendService;

    @Scheduled(cron = "0 0/5 9-20 * * MON-SAT", zone = "Asia/Kolkata")
    public void analyzeTrend() {
        log.info("Start of the analyzeTrend process");
        trendService.init();
        log.info("End of the analyzeTrend process");
    }
}