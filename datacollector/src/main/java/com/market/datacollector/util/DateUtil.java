package com.market.datacollector.util;

import lombok.NonNull;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public class DateUtil {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(AppConstants.DATE_FORMAT_OPTION, Locale.ENGLISH);

    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(AppConstants.DATE_FORMAT_SHORT_OPTION, Locale.ENGLISH);
    private static final DateTimeFormatter dbDateFormatter = DateTimeFormatter.ofPattern(AppConstants.DB_DATE_FORMAT_OPTION, Locale.ENGLISH);

    public static void main(String[] args) {
        getNiftyCurrentExpiryDate();
    }
    public static LocalDate convertStringToLocalDate(@NonNull String value) {
        return LocalDate.parse(value, formatter);
    }

    public static LocalDate convertShortStringToLocalDate(@NonNull String value) {
        return LocalDate.parse(value, dateFormatter);
    }

    public static LocalDate convertStringToDBLocalDate(@NonNull String value) {
        return LocalDate.parse(value, dbDateFormatter);
    }

    public static LocalDate getNiftyCurrentExpiryDate() {
        LocalDate today = LocalDate.now();
        // Find the next Tuesday
        return today.with(java.time.DayOfWeek.TUESDAY).isBefore(today)
                ? today.with(java.time.DayOfWeek.TUESDAY).plusWeeks(1)
                : today.with(java.time.DayOfWeek.TUESDAY);
    }

    public static String getCurrentDateInCBFormat() {
        return LocalDate.now().format(dbDateFormatter);
    }

}
