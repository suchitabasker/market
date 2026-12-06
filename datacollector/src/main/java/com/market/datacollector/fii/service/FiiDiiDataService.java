package com.market.datacollector.fii.service;

import com.market.datacollector.fii.dto.FiiDiiApiResponseDTO;
import com.market.datacollector.fii.entity.FiiDiiDataEntity;
import com.market.datacollector.fii.repository.FiiDiiDataRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class FiiDiiDataService {

    private final RestTemplate restTemplate;
    private final FiiDiiDataRepository fiiDiiDataRepository;
    private final ObjectMapper objectMapper;

    private static final String FII_DII_API_URL = "https://www.nseindia.com/api/fiidiiTradeReact";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    public void fetchAndSaveFiiDiiData() {
        try {
            log.info("Starting fetchAndSaveFiiDiiData process");
            //String response = restTemplate.getForObject(FII_DII_API_URL, String.class);

            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/117.0 Safari/537.36");

            HttpEntity<String> entity1 = new HttpEntity<>(headers);
            ResponseEntity<String> responseEntity = restTemplate.exchange(FII_DII_API_URL, HttpMethod.GET, entity1, String.class);
log.info("Response from FII/DII API: {}", responseEntity.getBody());
            String response = responseEntity.getBody();
            List<FiiDiiApiResponseDTO.FiiDiiData> dataList = objectMapper.readValue(
                    response,
                    objectMapper.getTypeFactory().constructCollectionType(List.class, FiiDiiApiResponseDTO.FiiDiiData.class)
            );

            for (FiiDiiApiResponseDTO.FiiDiiData data : dataList) {
                FiiDiiDataEntity entity = FiiDiiDataEntity.builder()
                        .date(LocalDate.parse(data.getDate(), DATE_FORMATTER))
                        .category(data.getCategory())
                        .buyValue(new BigDecimal(data.getBuyValue().replace(",", "")))
                        .sellValue(new BigDecimal(data.getSellValue().replace(",", "")))
                        .netValue(new BigDecimal(data.getNetValue().replace(",", "")))
                        .build();
                fiiDiiDataRepository.save(entity);
            }

            log.info("Successfully saved FII/DII data to the database");
        } catch (Exception e) {
            log.error("Error while fetching or saving FII/DII data", e);
        }
    }

/*
    @PostConstruct
    public void init() {
        fetchAndSaveFiiDiiData();
    }
*/
}