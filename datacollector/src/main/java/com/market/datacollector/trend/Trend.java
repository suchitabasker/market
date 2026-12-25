package com.market.datacollector.trend;

public enum Trend {
    STRONG_BUY(1),
    BUY(2),
    NEUTRAL(0),
    STRONG_SELL(-2),
    SELL(-1);

    private final int value;

    Trend(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static Trend fromValue(int value) {
        for (Trend trend : Trend.values()) {
            if (trend.value == value) {
                return trend;
            }
        }
        throw new IllegalArgumentException("Invalid value for Trend: " + value);
    }
}