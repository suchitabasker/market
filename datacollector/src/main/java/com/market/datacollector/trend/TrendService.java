package com.market.datacollector.trend;

import com.market.datacollector.commodity.entity.CommodityPrice;
import com.market.datacollector.commodity.reository.CommodityPriceRepository;
import com.market.datacollector.fii.entity.FiiDiiDataEntity;
import com.market.datacollector.globalmarket.entity.GlobalIndex;
import com.market.datacollector.fii.repository.FiiDiiDataRepository;
import com.market.datacollector.globalmarket.repository.GlobalIndexRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class TrendService {

    private final GlobalIndexRepository globalIndexRepository;
    private final CommodityPriceRepository commodityListingRepository;
    private final FiiDiiDataRepository fiiDiiDataRepository;

    @PostConstruct
    public void init() {
        log.info("TrendService initialized");

        String giftNiftyTrend = getGiftNiftyTrend();
        String crudePriceTrend = getCrudePriceTrend();
        String fiiDiiTrend = getFiiDiiTrend();
        log.info("GIFT NIFTY Trend, Crude Price Trend, FII/DII Trend: {}, {}, {}", giftNiftyTrend, crudePriceTrend, fiiDiiTrend);

        int strongBuyCount = 0;

        if (Trend.STRONG_BUY.name().equals(giftNiftyTrend)) {
            strongBuyCount++;
        }
        if (Trend.STRONG_BUY.name().equals(crudePriceTrend)) {
            strongBuyCount++;
        }
        if (Trend.STRONG_BUY.name().equals(fiiDiiTrend)) {
            strongBuyCount++;
        }

        String overallTrend;
        if (strongBuyCount >= 2) {
            overallTrend = Trend.STRONG_BUY.name();
        } else if (strongBuyCount == 1) {
            overallTrend = Trend.BUY.name();
        } else {
            overallTrend = Trend.SELL.name();
        }

        log.info("Overall Market Trend: {}", overallTrend);
    }
    public String getGiftNiftyTrend() {
        log.info("Fetching GIFT NIFTY trend from GlobalIndexRepository");
        Optional<GlobalIndex> giftNifty = globalIndexRepository.findFirstByIndexName("GIFT NIFTY");
        if (giftNifty.isPresent() && giftNifty.get().getPrice().compareTo(BigDecimal.ZERO) > 0) {
            if (giftNifty.get().getPercentageChange().compareTo(BigDecimal.ZERO) > .25) {
                log.info("GIFT NIFTY trend is UP");
                return Trend.STRONG_BUY.name();
            }
            return Trend.BUY.name();
        }
        log.info("GIFT NIFTY trend is DOWN or data not available");
        return Trend.SELL.name();
    }

    public String getCrudePriceTrend() {
        log.info("Fetching Crude Oil price trend from CommodityPriceRepository");
        Optional<CommodityPrice> crudePrice = commodityListingRepository.findFirstByCommodityName("Crude Oil");
        if (crudePrice.isPresent() && crudePrice.get().getPriceChange().compareTo(BigDecimal.ZERO) < 0) {
            if (crudePrice.get().getPriceChangePercentage().compareTo(BigDecimal.ZERO) < -1) {
                log.info("Crude Oil price trend is STRONG BUY");
                return Trend.STRONG_BUY.name();
            }
            return Trend.BUY.name();
        }
        log.info("Crude Oil price trend is DOWN or data not available");
        return Trend.SELL.name();
    }

    public String getFiiDiiTrend() {
        log.info("Fetching FII and DII data from FiiDiiDataRepository");
        Optional<FiiDiiDataEntity> fiiData = fiiDiiDataRepository.findLatestByCategory("FII/FPI");
        Optional<FiiDiiDataEntity> diiData = fiiDiiDataRepository.findLatestByCategory("DII");
        log.info("FII Data: {}, DII Data: {}", fiiData, diiData);
        if (fiiData.isPresent() && diiData.isPresent()) {
            log.info("FII and DII data found, calculating trend");
            BigDecimal fiiValue = fiiData.get().getNetValue();
            BigDecimal diiValue = diiData.get().getNetValue();
            if (fiiValue.compareTo(BigDecimal.ZERO) > 0 && fiiValue.add(diiValue).compareTo(BigDecimal.ZERO) > 0) {
                return Trend.BUY.name();
            }
        }
        log.info("FII and DII trend is DOWN or data not available");
        return Trend.SELL.name();
    }
}