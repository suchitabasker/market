package com.market.datacollector.globalmarket.services;


import com.market.datacollector.globalmarket.dto.GlobalIndicesApiResponseDTO;
import com.market.datacollector.globalmarket.entity.GlobalIndex;
import com.market.datacollector.globalmarket.repository.GlobalIndexRepository;
import com.market.datacollector.trend.Trend;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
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
@AllArgsConstructor
public class GlobalIndexService {

    private final GlobalIndexRepository globalIndexRepository;

    public Trend compareGiftNiftyTrend() {
        log.info("Comparing GIFT NIFTY trend with the latest record and the record from 15 minutes ago");
        Trend trend = Trend.NEUTRAL;
        try {
            GlobalIndex latestRecord = fetchLatestRecord("GIFT NIFTY");
            return getGiftNiftyCurrentTrend(latestRecord);

/*
            GlobalIndex previousRecord = fetchRecordFromPast("GIFT NIFTY", latestRecord.getLastUpdatedTime().minusMinutes(15));
            if (previousRecord == null) return Trend.NEUTRAL;

            return getFinalTrend(latestRecord.getPrice(), previousRecord.getPrice(), latestRecord.getHigh(), latestRecord.getLow());
*/
        } catch (Exception e) {
            log.error("Error while comparing GIFT NIFTY trend", e);
        }
        return Trend.NEUTRAL;
    }

    private Trend getGiftNiftyCurrentTrend(GlobalIndex currentStatus) {
        if (currentStatus == null) {
            log.warn("Latest record for GIFT NIFTY is null");
            return Trend.NEUTRAL;
        }
        BigDecimal percentageChange = currentStatus.getPercentageChange();

        if (percentageChange.compareTo(BigDecimal.valueOf(0.5)) > 0) {
            return Trend.STRONG_BUY;
        } else if (percentageChange.compareTo(BigDecimal.valueOf(0.2)) > 0) {
            return Trend.BUY;
        } else if (percentageChange.compareTo(BigDecimal.valueOf(-0.5)) < 0) {
            return Trend.STRONG_SELL;
        } else if (percentageChange.compareTo(BigDecimal.valueOf(-0.2)) < 0) {
            return Trend.SELL;
        }

        return Trend.NEUTRAL; // Placeholder for actual trend calculation logic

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