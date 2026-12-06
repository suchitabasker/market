package com.market.datacollector.commodity.dto;

import lombok.Data;

import java.util.List;

@Data
public class CommodityApiResponseDTO {
    private long lastUpdated;
    private List<List<String>> dataList;
}