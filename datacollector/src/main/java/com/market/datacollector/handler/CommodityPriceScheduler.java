package com.market.datacollector.handler;

import com.market.datacollector.commodity.services.CommodityPriceService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class CommodityPriceScheduler {

    private final CommodityPriceService commodityPriceService;

    @Scheduled(cron = "0 0/30 * * * ?", zone = "Asia/Kolkata") // Runs every 30 minutes
    public void fetchCommodityPrices() {
        log.info("Starting scheduled task to fetch commodity prices");
        commodityPriceService.fetchAndSaveCommodityPrices();
        log.info("Completed scheduled task to fetch commodity prices");
    }

    @PostConstruct
    public void init() {
        log.info("Initializing CommodityPriceScheduler and fetching initial commodity prices");
        commodityPriceService.fetchAndSaveCommodityPrices();
    }
}
