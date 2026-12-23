package com.market.datacollector.nse.mapper;

import com.market.datacollector.nse.repository.entity.NSEIndexData;
import com.market.datacollector.nse.response.model.NSEIndexDataDTO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class NSEIndexDataMapper {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    public static NSEIndexData toEntity(NSEIndexDataDTO dto) {
        NSEIndexData entity = new NSEIndexData();
        entity.setIndexName(dto.getIndexName());
        entity.setOpen(dto.getOpen());
        entity.setHigh(dto.getHigh());
        entity.setLow(dto.getLow());
        entity.setLast(dto.getLast());
        entity.setPreviousClose(dto.getPreviousClose());
        entity.setPercChange(dto.getPercChange());
        entity.setYearHigh(dto.getYearHigh());
        entity.setYearLow(dto.getYearLow());

        LocalDateTime dateTime = LocalDateTime.parse(dto.getTimeVal(), formatter);
        entity.setTradeDate(dateTime.toLocalDate());
        entity.setTradeTime(dateTime.toLocalTime());

        entity.setIndicativeClose(dto.getIndicativeClose());
        entity.setIcChange(dto.getIcChange());
        entity.setIcPerChange(dto.getIcPerChange());
        entity.setIsConstituents(dto.getIsConstituents());
        entity.setIndicativeCASValue(dto.getIndicativeCASValue());
        entity.setIicChange(dto.getIicChange());
        entity.setIicPerChange(dto.getIicPerChange());
        entity.setCasStatus(dto.getCasStatus());
        entity.setIndStatus(dto.getIndStatus());
        entity.setUuid(UUID.randomUUID());
        return entity;
    }
}
