package com.market.datacollector.handler;

import com.market.datacollector.nse.services.NiftyIndexService;
import com.market.datacollector.nse.services.RestClientService;
import com.market.datacollector.util.URLMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@Slf4j
public class NseIndiaHandler {

    private final RestClientService restClientService;
    private final NiftyIndexService niftyIndexService;

    private final String URL_NIFTY_OPTION = URLMapper.getNiftyOptionUrl();

    public NseIndiaHandler(RestClientService restClientService,
                           NiftyIndexService niftyIndexService) {
        this.restClientService = restClientService;
        this.niftyIndexService = niftyIndexService;
    }

    @Scheduled(cron = "0/30 * 09-20 * * MON-FRI", zone = "Asia/Kolkata")
    public void processNiftyOptionResponse() {
        log.info("Start of the processNiftyOptionResponse for {} ", URL_NIFTY_OPTION);

        var optionResponse = restClientService.processBankNiftyOptionData(URL_NIFTY_OPTION).getBody();
        if (ObjectUtils.isEmpty(optionResponse)) return;
        niftyIndexService.processNiftyIndexData(optionResponse);
        log.info("End of the processNiftyOptionResponse");
    }
}