package com.market.datacollector.commodity.reository;

import com.market.datacollector.commodity.entity.CommodityPrice;
import com.market.datacollector.globalmarket.entity.GlobalIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CommodityPriceRepository extends JpaRepository<CommodityPrice, Long> {
    Optional<CommodityPrice> findByCommodityName(String commodityName);

    @Query("SELECT c FROM CommodityPrice c WHERE c.commodityName = :commodityName order by c.createdDate desc limit 1")
    Optional<CommodityPrice> findFirstByCommodityName(@Param("commodityName") String commodityName);

}