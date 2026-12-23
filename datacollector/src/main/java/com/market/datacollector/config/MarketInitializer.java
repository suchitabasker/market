package com.market.datacollector.config;

import com.market.datacollector.nse.response.model.NSEIndexDataDTO;
import com.market.datacollector.nse.services.NSEIndexDataService;
import com.market.datacollector.util.AppConstants;
import jakarta.annotation.Nullable;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MarketInitializer {

    NSEIndexDataService nseIndexDataService;

    @Nullable
    NSEIndexDataDTO currentNiftyStatus = null;

    @PostConstruct
    public void init() {
        currentNiftyStatus = nseIndexDataService.getCurrentNiftyIndexStatus(AppConstants.INDEX_NIFTY_50);
    }

    public NSEIndexDataDTO getCurrentNiftyStatus() {
        return currentNiftyStatus;
    }

}
