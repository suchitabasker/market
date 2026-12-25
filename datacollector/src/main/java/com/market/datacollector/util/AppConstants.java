package com.market.datacollector.util;

import java.util.UUID;

public class AppConstants {

    public static final String DATE_FORMAT_OPTION = "dd-MMM-yyyy";

    public static final String DATE_FORMAT_SHORT_OPTION = "dd-MM-yyyy";
    public static final String DB_DATE_FORMAT_OPTION = "yyyy-MM-dd";
    public static final String URL_BANK_NIFTY_OPTION = "https://www.nseindia.com/api/option-chain-indices?symbol=BANKNIFTY";
    public static final String URL_DII_FII_POSITION = "https://www.nseindia.com/api/fiidiiTradeReact";
    public static final int OPTION_TYPE_CALL = 1;
    public static final int OPTION_TYPE_PUT = 2;
    public static final Long INDEX_BANK_NIFTY = Long.valueOf(1);
    public static final Long INDEX_NIFTY = Long.valueOf(1);
    public static UUID getUUID() {
        return UUID.randomUUID();
    }

    public static final String URL_NSE_INDEX = "https://www.nseindia.in/api/NextApi/apiClient?functionName=getIndexData&&type=All";
    public static final String GLOBAL_INDICES_API_URL = "https://priceapi.moneycontrol.com/technicalCompanyData/globalMarket/getGlobalIndicesListingData?view=overview&deviceType=W";

    public static final String INDEX_NIFTY_50 = "NIFTY 50";

    //Trend Key
    public static final String TREND_CURRENT_OPTION_OI = "CURRENT_OPTION_OI";
    public static final String TREND_HISTORICAL_OPTION_CHANGE_OI = "HISTORICAL_OPTION_CHANGE_OI";
    public static final String TREND_GLOBAL_MARKET_STATE = "GLOBAL_MARKET_STATE";
    public static final String TREND_COMMODITY_MARKET_STATE = "COMMODITY_MARKET_STATE";
    public static final String TREND_INVESTOR_MARKET_STATE = "INVESTOR_MARKET_STATE";
}
