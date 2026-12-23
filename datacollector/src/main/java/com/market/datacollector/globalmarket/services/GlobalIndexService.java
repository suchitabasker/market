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

    @Scheduled(fixedRate = 60000) // Runs every 1 min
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
                            .high(new BigDecimal(data.get(5).replace(",", ""))) // "percentage change"
                            .low(new BigDecimal(data.get(6).replace(",", ""))) // "percentage change"
                            .open(new BigDecimal(data.get(7).replace(",", ""))) // "percentage change"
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

    public Trend compareGiftNiftyTrend() {
        log.info("Comparing GIFT NIFTY trend with the latest record and the record from 15 minutes ago");
        Trend trend = Trend.NEUTRAL;
        try {
            GlobalIndex latestRecord = fetchLatestRecord("GIFT NIFTY");
            if (latestRecord == null) return Trend.NEUTRAL;

            GlobalIndex previousRecord = fetchRecordFromPast("GIFT NIFTY", latestRecord.getLastUpdatedTime().minusMinutes(15));
            if (previousRecord == null) return Trend.NEUTRAL;

            return getFinalTrend(latestRecord.getPrice(), previousRecord.getPrice(), latestRecord.getHigh(), latestRecord.getLow());
        } catch (Exception e) {
            log.error("Error while comparing GIFT NIFTY trend", e);
        }
        return Trend.NEUTRAL;
    }

    private GlobalIndex fetchLatestRecord(String indexName) {
        Optional<GlobalIndex> latestRecordOpt = globalIndexRepository.findFirstByIndexName(indexName);
        if (latestRecordOpt.isEmpty()) {
            log.warn("No latest record found for {}", indexName);
            return null;
        }
        return latestRecordOpt.get();
    }

    private GlobalIndex fetchRecordFromPast(String indexName, LocalDateTime timestamp) {
        Optional<GlobalIndex> recordOpt = globalIndexRepository.findFirstByIndexNameAndLastUpdatedTime(indexName, timestamp);
        if (recordOpt.isEmpty()) {
            log.warn("No record found for {} from {}", indexName, timestamp);
            return null;
        }
        return recordOpt.get();
    }

    /**
     * Calculates the trend based on the percentage change between the latest price and the previous price.
     *
     * @param latestPrice   The latest price of the index.
     * @param previousPrice The previous price of the index.
     * @return The calculated Trend (STRONG_BUY, BUY, SELL, STRONG_SELL, NEUTRAL).
     */
    private Trend determinePercentageChangeTrend(BigDecimal latestPrice, BigDecimal previousPrice) {
        BigDecimal percentageChange = latestPrice.subtract(previousPrice)
                .divide(previousPrice, 4, BigDecimal.ROUND_HALF_UP)
                .multiply(BigDecimal.valueOf(100));

        if (percentageChange.compareTo(BigDecimal.valueOf(0.50)) > 0) {
            return Trend.STRONG_BUY;
        } else if (percentageChange.compareTo(BigDecimal.valueOf(0.20)) > 0) {
            return Trend.BUY;
        } else if (percentageChange.compareTo(BigDecimal.valueOf(-0.20)) < 0 && percentageChange.compareTo(BigDecimal.valueOf(-0.25)) >= 0) {
            return Trend.SELL;
        } else if (percentageChange.compareTo(BigDecimal.valueOf(-0.50)) < 0) {
            return Trend.STRONG_SELL;
        }

        return Trend.NEUTRAL;
    }

    private Trend calculateHighLowTrend(BigDecimal price, BigDecimal high, BigDecimal low) {
        BigDecimal trendValue = price.subtract(high).add(price.subtract(low));

        if (trendValue.compareTo(BigDecimal.valueOf(100)) > 0) {
            return Trend.STRONG_SELL;
        } else if (trendValue.compareTo(BigDecimal.valueOf(50)) > 0) {
            return Trend.SELL;
        } else if (trendValue.compareTo(BigDecimal.valueOf(-50)) < 0 && trendValue.compareTo(BigDecimal.valueOf(-100)) >= 0) {
            return Trend.BUY;
        } else if (trendValue.compareTo(BigDecimal.valueOf(-100)) < 0) {
            return Trend.STRONG_BUY;
        }

        return Trend.NEUTRAL;
    }

    private Trend getFinalTrend(BigDecimal latestPrice, BigDecimal previousPrice, BigDecimal high, BigDecimal low) {
        // Calculate trends using both methods
        Trend percentageChangeTrend = determinePercentageChangeTrend(latestPrice, previousPrice);
        Trend priceRangeTrend = calculateHighLowTrend(latestPrice, high, low);

        // Determine the final trend based on priority or combination logic
        if (percentageChangeTrend == Trend.STRONG_BUY || priceRangeTrend == Trend.STRONG_BUY) {
            return Trend.STRONG_BUY;
        } else if (percentageChangeTrend == Trend.BUY || priceRangeTrend == Trend.BUY) {
            return Trend.BUY;
        } else if (percentageChangeTrend == Trend.STRONG_SELL || priceRangeTrend == Trend.STRONG_SELL) {
            return Trend.STRONG_SELL;
        } else if (percentageChangeTrend == Trend.SELL || priceRangeTrend == Trend.SELL) {
            return Trend.SELL;
        }
        return Trend.NEUTRAL;
    }
}