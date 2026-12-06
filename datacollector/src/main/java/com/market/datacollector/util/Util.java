package com.market.datacollector.util;

import java.math.BigDecimal;
import java.sql.Time;

public class Util {

    public static BigDecimal convertDoubleToBigDecimal(Double value) {
        if (value == null) {
            return BigDecimal.ZERO; // Handle null case safely
        }
        return BigDecimal.valueOf(value);
    }

    public static BigDecimal convertDoubleToBigDecimal(Object value) {
        if (value == null) {
            return BigDecimal.ZERO; // Handle null case safely
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal) value; // Return directly if it's already a BigDecimal
        }
        return BigDecimal.valueOf((Double) value);
    }

    public static String getTimeAsString(Time time) {
        if (time == null) {
            return null;
        }

        return time.toLocalTime().toString();   // HH:mm:ss
    }
}
