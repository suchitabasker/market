package com.market.datacollector.nse.services;

import com.market.datacollector.nse.mapper.NSEIndexDataMapper;
import com.market.datacollector.nse.repository.entity.NSEIndexData;
import com.market.datacollector.nse.repository.services.NSEIndexDataRepository;
import com.market.datacollector.nse.response.model.NSEIndexDataDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
@Slf4j
public class NSEIndexDataService {

    private final NSEIndexDataRepository repository;
    private final ObjectMapper objectMapper;

    public void processNSEIndexData(String jsonResponse) {
        try {
            Map<String, List<NSEIndexDataDTO>> responseMap = objectMapper.readValue(jsonResponse, new TypeReference<>() {});
            List<NSEIndexDataDTO> indexDataDTOList = responseMap.get("data");
            saveIndexData(indexDataDTOList);
        } catch (Exception e) {
            log.error("Error processing index data", e);
        }
    }
    public void saveIndexData(List<NSEIndexDataDTO> indexDataDTOList) {
        List<NSEIndexData> entities = indexDataDTOList.stream()
                .map(NSEIndexDataMapper::toEntity)
                .toList();
        repository.saveAll(entities);
    }

}
