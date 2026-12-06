package com.market.datacollector.handler;

import com.market.datacollector.fii.service.FiiDiiDataService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FiiDiiDataScheduler {

    private final FiiDiiDataService fiiDiiDataService;

    @Scheduled(cron = "0 0 8 * * ?", zone = "Asia/Kolkata")
    public void scheduleFiiDiiDataFetch() {
        fiiDiiDataService.fetchAndSaveFiiDiiData();
    }

    @PostConstruct
    public void init() {
        scheduleFiiDiiDataFetch();
    }
}