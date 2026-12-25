package com.market.datacollector.trend;

import com.market.datacollector.analytics.dto.OptionDataSummaryDto;
import com.market.datacollector.analytics.repository.NiftyOptionRepository;
import com.market.datacollector.analytics.services.NiftyOptionDataProcessorService;
import com.market.datacollector.commodity.entity.CommodityPrice;
import com.market.datacollector.commodity.entity.TrendIndicator;
import com.market.datacollector.commodity.reository.CommodityPriceRepository;
import com.market.datacollector.config.MarketInitializer;
import com.market.datacollector.fii.entity.FiiDiiDataEntity;
import com.market.datacollector.globalmarket.entity.GlobalIndex;
import com.market.datacollector.fii.repository.FiiDiiDataRepository;
import com.market.datacollector.globalmarket.repository.GlobalIndexRepository;
import com.market.datacollector.globalmarket.services.GlobalIndexService;
import com.market.datacollector.nse.services.NSEIndexDataService;
import com.market.datacollector.trend.repository.TrendIndicatorRepository;
import com.market.datacollector.util.AppConstants;
import com.market.datacollector.util.DateUtil;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class TrendService {

    private final GlobalIndexRepository globalIndexRepository;
    private final CommodityPriceRepository commodityListingRepository;
    private final FiiDiiDataRepository fiiDiiDataRepository;
    private final TrendIndicatorRepository trendIndicatorRepository;
    private final NiftyOptionRepository niftyOptionRepository;
    private final GlobalIndexService globalIndexService;
    private final MarketInitializer marketInitializer;

    private final NiftyOptionDataProcessorService niftyOptionDataProcessorService;

    Map<LocalTime, Object> resultMap = new HashMap<>();

    @PostConstruct
    public void init() {
        log.info("TrendService initialized");

        String giftNiftyTrend = getGiftNiftyTrend();
        String crudePriceTrend = getCrudePriceTrend();
        String fiiDiiTrend = getFiiDiiTrend();

        LocalDate tradeDate = LocalDate.parse(DateUtil.getCurrentDateInCBFormat(), DateTimeFormatter.ofPattern(AppConstants.DB_DATE_FORMAT_OPTION, Locale.ENGLISH));
        Map<String, Trend> optionChangeTrend = niftyOptionDataProcessorService.getOptionChangeTrend(tradeDate);

        log.info("optionChangeTrend {} ",optionChangeTrend);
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
        LocalDate expiryDate = DateUtil.getNiftyCurrentExpiryDate();

        // Format the expiry date to "dd-MMM-yyyy"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(AppConstants.DB_DATE_FORMAT_OPTION, Locale.ENGLISH);
        String formattedDate = expiryDate.format(formatter);

        Trend optionTrend = processAndDetermineOptionTrend(DateUtil.getCurrentDateInCBFormat(), formattedDate );
        if (Trend.STRONG_BUY.name().equals(optionTrend.name())) {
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

        Trend optionChainTrend =  analyzeChangeInOptionTrend();

        // Save optionTrend data to TrendIndicator table
        TrendIndicator trendIndicator = TrendIndicator.builder()
                .investorTrend(fiiDiiTrend)
                .commodityTrend(crudePriceTrend)
                .globalMarketTrend(giftNiftyTrend)
                .optionTrend(optionTrend.name())
                .overallTrend(overallTrend)
                .optionChangeTrend(optionChangeTrend.get(AppConstants.TREND_HISTORICAL_OPTION_CHANGE_OI).name())
                .currentOptionTrend(optionChangeTrend.get(AppConstants.TREND_CURRENT_OPTION_OI).name())
                .build();

        trendIndicatorRepository.save(trendIndicator);


        log.info("\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n" +
                        "********* GIFT NIFTY Trend: {} \n" +
                        "********* Crude Price Trend: {}\n" +
                        "********* FII/DII Trend: {}\n" +
                        "********* Option Trend: {}\n" +
                        "********* Option Chain Trend: {}\n" +
                        "+++++++++++++++++++++++++ OVERALL TREND: {} +++++++++++++++++++++++++\n" +
                        "++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++",
                giftNiftyTrend, crudePriceTrend, fiiDiiTrend, optionTrend.name(), optionChangeTrend, overallTrend);
    }

    private String getGiftNiftyTrend() {
        log.info("Fetching GIFT NIFTY trend from GlobalIndexRepository");
        Trend trend = globalIndexService.compareGiftNiftyTrend();
/*
        Optional<GlobalIndex> giftNifty = globalIndexRepository.findFirstByIndexName("GIFT NIFTY");
        if (giftNifty.isPresent() && giftNifty.get().getPrice().compareTo(BigDecimal.ZERO) > 0) {
            if (giftNifty.get().getPercentageChange().compareTo(BigDecimal.ZERO) > .25) {
                log.info("GIFT NIFTY trend is UP");
                return Trend.STRONG_BUY.name();
            }
            return Trend.BUY.name();
        }
*/
        log.info("GIFT NIFTY trend is DOWN or data not available");
        return trend.name();
    }

    private String getCrudePriceTrend() {
        log.info("Fetching Crude Oil price trend from CommodityPriceRepository");
        Optional<CommodityPrice> crudePrice = commodityListingRepository.findFirstByCommodityName("Crude Oil");
        if (crudePrice.isPresent() && crudePrice.get().getPriceChange().compareTo(BigDecimal.ZERO) < 0) {
            if (crudePrice.get().getPriceChangePercentage().compareTo(BigDecimal.valueOf(-1)) <= 0) {
                log.info("Crude Oil price trend is STRONG BUY");
                return Trend.STRONG_BUY.name();
            }
            return Trend.BUY.name();
        }
        log.info("Crude Oil price trend is DOWN or data not available");
        return Trend.SELL.name();
    }

    private String getFiiDiiTrend() {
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


    private OptionSumDto processOptionData(String tradeDateStr, String expiryDateStr) {
        log.info("Processing option data for tradeDate: {} and expiryDate: {}", tradeDateStr, expiryDateStr);
        LocalDate expiryDate = LocalDate.parse(expiryDateStr, DateTimeFormatter.ofPattern(AppConstants.DB_DATE_FORMAT_OPTION, Locale.ENGLISH));
        LocalDate tradeDate = LocalDate.parse(tradeDateStr, DateTimeFormatter.ofPattern(AppConstants.DB_DATE_FORMAT_OPTION, Locale.ENGLISH));

        List<OptionDataSummaryDto> optionData = niftyOptionRepository.findOptionDataByTradeAndExpiryDate(tradeDate, expiryDate, marketInitializer.getCurrentNiftyStatus().getLast().intValue());

        long callOi = 0;
        long putOi = 0;
        long chgCallOi = 0;
        long chgPutOi = 0;

        LocalDate extractedTradeDate = tradeDate; // Use the tradeDate parameter
        LocalTime extractedTradeTime = null;
        LocalDateTime createdAt = LocalDateTime.now();

        for (OptionDataSummaryDto data : optionData) {
            if (extractedTradeTime == null) {
                extractedTradeTime = data.getTradeTimeMinute().toLocalTime(); // Extract time from DTO
            }
            if (data.getOptionType() == 1) { // Call
                callOi += data.getTotalOpenInterest();
                chgCallOi += data.getTotalChangeInOpenInterest();
            } else if (data.getOptionType() == 2) { // Put
                putOi += data.getTotalOpenInterest();
                chgPutOi += data.getTotalChangeInOpenInterest();
            }
        }

        long diff = putOi - callOi;
        BigDecimal putCallRatio = callOi > 0 ? BigDecimal.valueOf((double) putOi / callOi) : BigDecimal.ZERO;

        return new OptionSumDto(1, 2, callOi, putOi, diff, putCallRatio, extractedTradeDate, extractedTradeTime, createdAt, chgCallOi, chgPutOi);
    }

    private Trend processAndDetermineOptionTrend(String tradeDate, String expiryDate) {

        Trend trend = Trend.NEUTRAL;
        OptionSumDto optionSumDto = processOptionData(tradeDate, expiryDate);
        log.info("Processed OptionSumDto: {}", optionSumDto);
        // Determine the trend based on PCR
        BigDecimal pcr = optionSumDto.getPutCallRatio();

        if (pcr.compareTo(BigDecimal.valueOf(1.5)) > 0) {
            trend = Trend.STRONG_SELL;
        } else if (pcr.compareTo(BigDecimal.ONE) > 0) {
            trend = Trend.SELL;
        } else if (pcr.compareTo(BigDecimal.valueOf(0.9)) < 0) {
            trend = Trend.BUY;
        } else if (pcr.compareTo(BigDecimal.valueOf(0.8)) > 0) {
            trend = Trend.STRONG_BUY;
        }

        resultMap.put(optionSumDto.getTradeTime(), optionSumDto);
        log.info("Determined trend based on Result Map: {}. ", resultMap);
        return trend;
    }

    private Trend analyzeChangeInOptionTrend() {
        log.info("Analyzing change in option trend based on resultMap: {}", resultMap);
        // Ensure the resultMap has at least two entries to compare
        if (resultMap.size() < 2) {
            log.info("Not enough data to analyze trend changes.");
            return Trend.NEUTRAL;
        }

        // Sort the resultMap by time to get the latest and previous entries
        List<Map.Entry<LocalTime, Object>> sortedEntries = resultMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .toList();

        // Get the latest and previous OptionSumDto objects
        OptionSumDto previousDto = (OptionSumDto) sortedEntries.get(sortedEntries.size() - 2).getValue();
        OptionSumDto latestDto = (OptionSumDto) sortedEntries.get(sortedEntries.size() - 1).getValue();
        log.info("Comparing latest OptionSumDto: {} with previous OptionSumDto: {}", latestDto, previousDto);
        // Compare callOi
        long callOiDiff = latestDto.getCallOi() - previousDto.getCallOi();
        long putOiDiff = latestDto.getPutOi() - previousDto.getPutOi();

        if (callOiDiff > 0 && putOiDiff < 0) {
            log.info("Call OI increased by {}. Trend: SELL", Trend.STRONG_SELL.name());
            return Trend.STRONG_SELL;
        }
        if (callOiDiff < 0 && putOiDiff > 0) {
            log.info("Put OI increased by {}. Trend: BUY", Trend.STRONG_BUY.name());
            return Trend.STRONG_BUY;
        }
        log.info("Comparison complete between latest and previous OptionSumDto objects.");
        return Trend.NEUTRAL;
    }
}