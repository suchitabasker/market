package com.market.datacollector.handler;

import com.market.datacollector.nse.services.NSEIndexDataService;
import com.market.datacollector.nse.services.NiftyIndexService;
import com.market.datacollector.nse.services.RestClientService;
import com.market.datacollector.util.AppConstants;
import com.market.datacollector.util.URLMapper;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@Slf4j
@AllArgsConstructor
public class NseIndiaHandler {

    private final RestClientService restClientService;
    private final NSEIndexDataService nseIndexDataService;
    private final NiftyIndexService niftyIndexService;

    private final String URL_NSE_INDEX = AppConstants.URL_NSE_INDEX;

    @Scheduled(cron = "0 * 9-16 * * MON-FRI", zone = "Asia/Kolkata")
    public void processNiftyIndexResponse() {
        log.info("Start of the processNiftyOptionResponse for {} ", URL_NSE_INDEX);

        var optionResponse = restClientService.getApiResponse(URL_NSE_INDEX);
        if (ObjectUtils.isEmpty(optionResponse)) return;
        nseIndexDataService.processNSEIndexData(optionResponse.getBody());
        log.info("End of the processNiftyOptionResponse");
    }


    private final String URL_NIFTY_OPTION = URLMapper.getNiftyOptionUrl();

    @Scheduled(cron = "0/30 * 09-20 * * MON-FRI", zone = "Asia/Kolkata")
    public void processNiftyOptionResponse() {
        log.info("Start of the processNiftyOptionResponse for {} ", URL_NIFTY_OPTION);

        var optionResponse = restClientService.processBankNiftyOptionData(URL_NIFTY_OPTION).getBody();
        if (ObjectUtils.isEmpty(optionResponse)) return;
        niftyIndexService.processNiftyIndexData(optionResponse);
        log.info("End of the processNiftyOptionResponse");
    }

    @PostConstruct
    public void init() {
        processNiftyOptionResponse();
    }
}