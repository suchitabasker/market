package com.market.datacollector.fii.dto;

import lombok.Data;

import java.util.List;

@Data
public class FiiDiiApiResponseDTO {
    private List<FiiDiiData> data;

    @Data
    public static class FiiDiiData {
        private String date;
        private String category;
        private String buyValue;
        private String sellValue;
        private String netValue;
    }
}