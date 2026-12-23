package com.market.datacollector.handler;

import com.market.datacollector.globalmarket.dto.GlobalIndicesApiResponseDTO;
import com.market.datacollector.globalmarket.entity.GlobalIndex;
import com.market.datacollector.globalmarket.repository.GlobalIndexRepository;
import com.market.datacollector.util.AppConstants;
import lombok.AllArgsConstructor;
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

@Slf4j
@Service
@AllArgsConstructor
public class GlobalMarketScheduler {

    private final RestTemplate restTemplate;
    private final GlobalIndexRepository globalIndexRepository;
    private final ObjectMapper objectMapper;


    @Scheduled(fixedRate = 60000) // Runs every 1 min
    public void fetchAndSaveGlobalIndices() {
        try {
            String response = restTemplate.getForObject(AppConstants.GLOBAL_INDICES_API_URL, String.class);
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

}
