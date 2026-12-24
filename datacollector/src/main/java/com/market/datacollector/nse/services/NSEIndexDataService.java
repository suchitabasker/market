package com.market.datacollector.nse.services;

import com.market.datacollector.nse.mapper.NSEIndexDataMapper;
import com.market.datacollector.nse.repository.entity.NSEIndexData;
import com.market.datacollector.nse.repository.services.NSEIndexDataRepository;
import com.market.datacollector.nse.response.model.NSEIndexDataDTO;
import com.market.datacollector.util.AppConstants;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class NSEIndexDataService {

    private final NSEIndexDataRepository repository;
    private final ObjectMapper objectMapper;
    public static final String NSE_INDEX_DATA_KEY = "data";

    private BigDecimal nifty50LastValue = null;

    public void processNSEIndexData(String jsonResponse) {
        try {
            Map<String, List<NSEIndexDataDTO>> responseMap = objectMapper.readValue(jsonResponse, new TypeReference<>() {});
            List<NSEIndexDataDTO> indexDataDTOList = responseMap.get(NSE_INDEX_DATA_KEY);
            saveIndexData(indexDataDTOList);
        } catch (Exception e) {
            log.error("Error processing index data", e);
        }
    }

    public void saveIndexData(List<NSEIndexDataDTO> indexDataDTOList) {
        List<NSEIndexData> entities = indexDataDTOList.stream()
                .map(dto -> {
                    if (AppConstants.INDEX_NIFTY_50.equalsIgnoreCase(dto.getIndexName())) {
                        nifty50LastValue = dto.getLast(); // Assign value to class-level variable
                    }
                    return NSEIndexDataMapper.toEntity(dto);
                })
                .toList();
        repository.saveAll(entities);
    }

    public BigDecimal getNifty50LastValue() {
        return nifty50LastValue; // Provide a getter to access the value
    }

    public NSEIndexDataDTO getCurrentNiftyIndexStatus(String indexName) {
        Optional<NSEIndexData> optionalEntity = repository.findLatestNifty50Data(indexName);

        if (optionalEntity.isPresent()) {
            NSEIndexData entity = optionalEntity.get();
            NSEIndexDataDTO dto = new NSEIndexDataDTO();
            dto.setIndexName(entity.getIndexName());
            dto.setOpen(entity.getOpen());
            dto.setHigh(entity.getHigh());
            dto.setLow(entity.getLow());
            dto.setLast(entity.getLast());
            dto.setPreviousClose(entity.getPreviousClose());
            dto.setPercChange(entity.getPercChange());
            dto.setYearHigh(entity.getYearHigh());
            dto.setYearLow(entity.getYearLow());
            dto.setConstituents(entity.getConstituents());
            dto.setIndicativeClose(entity.getIndicativeClose());
            dto.setIcChange(entity.getIcChange());
            dto.setIcPerChange(entity.getIcPerChange());
            dto.setIsConstituents(entity.getIsConstituents());
            dto.setIndicativeCASValue(entity.getIndicativeCASValue());
            dto.setIicChange(entity.getIicChange());
            dto.setIicPerChange(entity.getIicPerChange());
            dto.setCasStatus(entity.getCasStatus());
            dto.setIndStatus(entity.getIndStatus());
            return dto;
        } else {
            log.warn("No data found for index name: {}", indexName);
            return null; // Return null or a default DTO if needed
            //throw new IllegalArgumentException("No data found for index name: " + indexName);
        }
    }
}
