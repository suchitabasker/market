package com.market.datacollector.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class URLMapper {

    public static String getNiftyOptionUrl() {
        // Get the next Nifty expiry date
        LocalDate expiryDate = DateUtil.getNiftyCurrentExpiryDate();

        // Format the expiry date to "dd-MMM-yyyy"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(AppConstants.DATE_FORMAT_OPTION, Locale.ENGLISH);
        String formattedDate = expiryDate.format(formatter);

        // Construct the dynamic URL
        return "https://www.nseindia.com/api/option-chain-v3?type=Indices&symbol=NIFTY&expiry=" + formattedDate;
    }
}
