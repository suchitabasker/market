package com.market.datacollector.nse.services;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@Slf4j
public class CookieManagerService {

    private static final Logger logger = LoggerFactory.getLogger(CookieManagerService.class);

    @Value("${app.cookies.file.path}")
    private String cookieConfigPath;

    public HttpHeaders getNseIndiaHttpHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
        headers.add("Connection", "keep-alive");
        headers.add("Cache-Control", "max-age=0");
        headers.add("Upgrade-Insecure-Requests", "1");
        headers.add("Accept-Language", "en-US,en;q=0.9");
        headers.add("Accept-Encoding", "identity");
        headers.add("Referer", "https://www.nseindia.com/");
        headers.add("DNT", "1");
        headers.add("Content-Security-Policy", "font-src *; default-src 'self' *; img-src * data: https://www.google.co.in https://www.google-analytics.com www.google-analytics.com https://nse-widget.interface.ai; style-src * 'self' 'unsafe-inline'; script-src 'self' 'unsafe-inline' 'unsafe-eval' *.youtube.com *.gstatic.com https://www.google.com/ *.cloudflare.com *.googletagmanager.com *.highcharts.com *.go-mpulse.net https://stats.g.doubleclick.net/ https://www.google.com/ *.doubleclick.net https://nse-uat-widget.interface.ai/widget-loader.js www.google-analytics.com *.g.doubleclick.net/ https://analytics.google.com/ https://nse-widget.interface.ai");
        headers.add("Strict-Transport-Security", "max-age=31536000 ; includeSubDomains ; preload");
        headers.add("Content-Type", "application/json; charset=utf-8");
        headers.add("", "");
        headers.add("", "");

        String cookieValue = getCookieValue();
        if (cookieValue != null) {
            headers.add("Cookie", cookieValue);
        }
        return headers;
    }

    private String getCookieValue() {
        String cookie = null;
        try {
            log.info("Start of the method getCookieValue");
            cookie = readCookieFromFile();
            log.info("End of the method getCookieValue {}", cookie);
        } catch (Exception e) {
            log.error("Exception occured while getting cookies", e);
            e.printStackTrace();
        }
        return cookie;
    }
    private String readCookieFromFile() {
        String fileName = cookieConfigPath + "/cookie.dat";
        Path filePath = Paths.get(fileName);
        String value = null;
        try {
            value = Files.readString(filePath);
            log.debug("Current cookie value {}", value);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return value;
    }
}
