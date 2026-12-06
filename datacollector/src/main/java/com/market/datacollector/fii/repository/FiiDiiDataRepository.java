package com.market.datacollector.fii.repository;


import com.market.datacollector.commodity.entity.CommodityPrice;
import com.market.datacollector.fii.entity.FiiDiiDataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FiiDiiDataRepository extends JpaRepository<FiiDiiDataEntity, Long> {

    @Query("SELECT f FROM FiiDiiDataEntity f WHERE f.category = :category ORDER BY f.date DESC limit 1 ")
    Optional<FiiDiiDataEntity> findLatestByCategory(@Param("category") String category);
}
