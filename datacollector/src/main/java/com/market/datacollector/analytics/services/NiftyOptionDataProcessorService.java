package com.market.datacollector.analytics.services;

import com.market.datacollector.analytics.dto.OptionDataSummary;
import com.market.datacollector.analytics.repository.NiftyOptionRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NiftyOptionDataProcessorService {

    @Autowired
    private NiftyOptionRepository niftyOptionRepository;

    @Data
    public static class ProcessedOptionData {
        private LocalDateTime timestamp;
        private BigDecimal callValue;
        private BigDecimal putValue;
        private BigDecimal niftyValue;
    }

    public List<ProcessedOptionData> processOptionData() {
        LocalDate expiryDate = LocalDate.parse("2026-08-11");
        LocalDate tradeDate = LocalDate.parse("2026-08-07");
        List<OptionDataSummary> summaries = niftyOptionRepository.fetchOptionData(expiryDate, tradeDate);
        //List<OptionDataSummary> summaries = niftyOptionRepository.fetchOptionData("2026-08-11", "2028-08-07"); // Example usage, replace with actual parameters

        Map<LocalDateTime, List<OptionDataSummary>> groupedByMinute = summaries.stream()
                .collect(Collectors.groupingBy(OptionDataSummary::getTradeMinute));

        return groupedByMinute.entrySet().stream().map(entry -> {
            LocalDateTime timestamp = entry.getKey();
            BigDecimal callValue = entry.getValue().stream()
                    .filter(data -> data.getOptionType() == 1)
                    .map(OptionDataSummary::getTotalOpenInterest)
                    .findFirst()
                    .orElse(BigDecimal.ZERO);
            BigDecimal putValue = entry.getValue().stream()
                    .filter(data -> data.getOptionType() == 2)
                    .map(OptionDataSummary::getTotalOpenInterest)
                    .findFirst()
                    .orElse(BigDecimal.ZERO);
            BigDecimal niftyValue = entry.getValue().stream()
                    .map(OptionDataSummary::getNiftyValue)
                    .findFirst()
                    .orElse(BigDecimal.ZERO);

            ProcessedOptionData processedData = new ProcessedOptionData();
            processedData.setTimestamp(timestamp);
            processedData.setCallValue(callValue);
            processedData.setPutValue(putValue);
            processedData.setNiftyValue(niftyValue);

            return processedData;
        }).collect(Collectors.toList());
    }
}
