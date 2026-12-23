package com.market.datacollector.trend.repository;

import com.market.datacollector.commodity.entity.TrendIndicator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrendIndicatorRepository extends JpaRepository<TrendIndicator, Long> {
}