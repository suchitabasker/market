package com.market.datacollector.globalmarket.services;


import com.market.datacollector.globalmarket.dto.GlobalIndicesApiResponseDTO;
import com.market.datacollector.globalmarket.entity.GlobalIndex;
import com.market.datacollector.globalmarket.repository.GlobalIndexRepository;
import com.market.datacollector.trend.Trend;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class GlobalIndexService {

    private final RestTemplate restTemplate;
    private final GlobalIndexRepository globalIndexRepository;
    private final ObjectMapper objectMapper;

    private static final String GLOBAL_INDICES_API_URL = "https://priceapi.moneycontrol.com/technicalCompanyData/globalMarket/getGlobalIndicesListingData?view=overview&deviceType=W";

    @Scheduled(fixedRate = 300000) // Runs every 5 min
    public void fetchAndSaveGlobalIndices() {
        try {
            String response = restTemplate.getForObject(GLOBAL_INDICES_API_URL, String.class);
            log.info("Fetched global indices data");
            GlobalIndicesApiResponseDTO apiResponse = objectMapper.readValue(response, GlobalIndicesApiResponseDTO.class);

            for (GlobalIndicesApiResponseDTO.MarketData marketData : apiResponse.getDataList()) {
                List<List<String>> dataList = marketData.getData();
                for (List<String> data : dataList) {
                    GlobalIndex globalIndex = GlobalIndex.builder()
                            .indexName(data.get(1)) // "name"
                            .price(new BigDecimal(data.get(2).replace(",", ""))) // "price"
                            .change(new BigDecimal(data.get(3).replace(",", ""))) // "change"
                            .percentageChange(new BigDecimal(data.get(4).replace(",", ""))) // "percentage change"
                            .lastUpdatedTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(data.get(21))), ZoneId.of("Asia/Kolkata"))) // "last_updated"
                            .build();
                    globalIndexRepository.save(globalIndex);
                }
            }

            log.info("Successfully saved global indices to the database");
        } catch (Exception e) {
            log.error("Error while fetching or saving global indices", e);
        }
    }

    public void compareGiftNiftyTrend() {
        try {
            log.info("Comparing GIFT NIFTY trend with the latest record and the record from 15 minutes ago");

            // Fetch the latest record
            Optional<GlobalIndex> latestRecordOpt = globalIndexRepository.findFirstByIndexName("GIFT NIFTY");
            if (latestRecordOpt.isEmpty()) {
                log.warn("No latest record found for GIFT NIFTY");
                return;
            }

            GlobalIndex latestRecord = latestRecordOpt.get();

            // Calculate the timestamp for 15 minutes ago
            LocalDateTime fifteenMinutesAgo = latestRecord.getLastUpdatedTime().minusMinutes(15);

            // Fetch the record from 15 minutes ago
            Optional<GlobalIndex> previousRecordOpt = globalIndexRepository.findFirstByIndexNameAndLastUpdatedTime("GIFT NIFTY", fifteenMinutesAgo);
            if (previousRecordOpt.isEmpty()) {
                log.warn("No record found for GIFT NIFTY from 15 minutes ago");
                return;
            }

            GlobalIndex previousRecord = previousRecordOpt.get();

            BigDecimal latestPrice = latestRecord.getPrice();
            BigDecimal previousPrice = previousRecord.getPrice();

            // Calculate percentage change
            BigDecimal percentageChange = latestPrice.subtract(previousPrice)
                    .divide(previousPrice, 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));

            String trend;
            if (percentageChange.compareTo(BigDecimal.valueOf(0.15)) > 0) {
                trend = Trend.STRONG_BUY.name();
            } else {
                trend = Trend.BUY.name();
            }

            log.info("GIFT NIFTY Trend: {}", trend);

        } catch (Exception e) {
            log.error("Error while comparing GIFT NIFTY trend", e);
        }
    }

    /*
    @PostConstruct
    public void fetchCommodityPricesAtStartup() {
        log.info("Running fetchCommodityPrices at application startup");
        fetchAndSaveGlobalIndices();
    }
*/

}