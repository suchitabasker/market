package com.market.datacollector.analytics.services;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;

public class TrendDataUtil {

    public static class TrendData {
        private BigDecimal oilPrice;
        private BigDecimal giftNifty;

        public TrendData(BigDecimal oilPrice, BigDecimal giftNifty) {
            this.oilPrice = oilPrice;
            this.giftNifty = giftNifty;
        }

        public BigDecimal getOilPrice() {
            return oilPrice;
        }

        public BigDecimal getGiftNifty() {
            return giftNifty;
        }
    }

    public static TrendData getLastTrendData(String filePath) {
        String lastLine = null;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (lastLine != null) {
            String[] values = lastLine.split(",");
            BigDecimal oilPrice = new BigDecimal(values[2].trim());
            BigDecimal giftNifty = new BigDecimal(values[3].trim());
            return new TrendData(oilPrice, giftNifty);
        }

        return null;
    }
}