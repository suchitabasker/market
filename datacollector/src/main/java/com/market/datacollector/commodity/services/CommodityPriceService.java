package com.market.datacollector.commodity.services;

import com.market.datacollector.commodity.dto.CommodityApiResponseDTO;
import com.market.datacollector.commodity.entity.CommodityPrice;
import com.market.datacollector.commodity.reository.CommodityPriceRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CommodityPriceService {

    private final RestTemplate restTemplate;
    private final CommodityPriceRepository commodityPriceRepository;
    private final ObjectMapper objectMapper;

    private static final String COMMODITY_API_URL = "https://priceapi.moneycontrol.com/technicalCompanyData/globalMarket/getCommodityListingData?view=overview&deviceType=W";

    public void fetchAndSaveCommodityPrices() {
        try {
            String response = restTemplate.getForObject(COMMODITY_API_URL, String.class);
            CommodityApiResponseDTO apiResponse = objectMapper.readValue(response, CommodityApiResponseDTO.class);

            List<List<String>> dataList = apiResponse.getDataList();
            for (List<String> data : dataList) {
                CommodityPrice commodityPrice = CommodityPrice.builder()
                        .commodityName(data.get(1)) // "name"
                        .price(new BigDecimal(data.get(2))) // "price"
                        .priceChange(new BigDecimal(data.get(3))) // "price change"
                        .priceChangePercentage(new BigDecimal(data.get(4))) // "price change percentage"
                        .highPrice(new BigDecimal(data.get(5))) // "high price"
                        .lowPrice(new BigDecimal(data.get(6))) // "low price"
                        .marketStatus(data.get(31)) // "market status"
                        .lastUpdatedTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(data.get(30))), ZoneId.of("Asia/Kolkata"))) // "last_updated"
                        .build();
                commodityPriceRepository.save(commodityPrice);
            }

            log.info("Successfully saved commodity prices to the database");
        } catch (Exception e) {
            log.error("Error while fetching or saving commodity prices", e);
        }
    }

/*
    @PostConstruct
    public void init() {
        fetchAndSaveCommodityPrices();
    }
*/
}