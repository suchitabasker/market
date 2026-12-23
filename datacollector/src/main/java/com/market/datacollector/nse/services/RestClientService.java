package com.market.datacollector.nse.services;

import com.market.datacollector.nse.response.NseIndexOptionResponse;
import com.market.datacollector.util.AppConstants;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class RestClientService {

    private static final Logger logger = LoggerFactory.getLogger(RestClientService.class);

    @Autowired
    private final RestTemplate restTemplate;

    @Autowired
    private CookieManagerService cookieManagerService;

    public RestClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private static int count = 0;

    public ResponseEntity<NseIndexOptionResponse> processBankNiftyOptionData(String url) {
        log.info("Start of the method processBankNiftyOptionData");
        HttpHeaders headers = cookieManagerService.getNseIndiaHttpHeaders();

        final HttpEntity<String> entity = new HttpEntity<String>(headers);
        ResponseEntity<NseIndexOptionResponse> responseEntity;
        try {
            log.debug("Calling the api.");
            responseEntity = restTemplate.exchange(url, HttpMethod.GET, entity, NseIndexOptionResponse.class);
            count++;
        } catch (Throwable ex) {
            log.error("Exception occured while connecting the url {}", AppConstants.URL_BANK_NIFTY_OPTION, ex);
            log.info("Count {} ", count);
            throw ex;
        }

        log.info("End of the method processBankNiftyOptionData");
        return responseEntity;
    }

    public ResponseEntity<String> getApiResponse(String url) {
        log.info("Start of the method processBankNiftyOptionData");
        HttpHeaders headers = cookieManagerService.getNseIndiaHttpHeaders();

        final HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<String> responseEntity;
        try {
            log.debug("Calling the API.");
            responseEntity = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            count++;
        } catch (Throwable ex) {
            log.error("Exception occurred while connecting to the URL {}", AppConstants.URL_BANK_NIFTY_OPTION, ex);
            log.info("Count {} ", count);
            throw ex;
        }

        log.info("End of the method processBankNiftyOptionData");
        return responseEntity;
    }
}

