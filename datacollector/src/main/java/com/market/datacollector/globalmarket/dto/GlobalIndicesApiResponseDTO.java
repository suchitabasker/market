package com.market.datacollector.globalmarket.dto;

import lombok.Data;

import java.util.List;

@Data
public class GlobalIndicesApiResponseDTO {
    private List<MarketData> dataList;

    @Data
    public static class MarketData {
        private String heading;
        private List<List<String>> data;
    }
}