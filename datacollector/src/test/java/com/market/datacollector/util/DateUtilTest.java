package com.market.datacollector.util;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class DateUtilTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void convertStringToLocalDate() {
    }

    @Test
    void convertShortStringToLocalDate() {
    }

    @Test
    void convertStringToDBLocalDate() {
    }

    @Test
    void getNiftyCurrentExpiryDate() {
        // Get the current date
        LocalDate today = LocalDate.now();

        // Calculate the expected next Tuesday
        LocalDate expectedExpiryDate = today.with(DayOfWeek.TUESDAY).isBefore(today)
                ? today.with(DayOfWeek.TUESDAY).plusWeeks(1)
                : today.with(DayOfWeek.TUESDAY);

        // Call the method under test
        LocalDate actualExpiryDate = DateUtil.getNiftyCurrentExpiryDate();
        log.info("Today: {}, Expected Expiry Date: {}, Actual Expiry Date: {}", today, expectedExpiryDate, actualExpiryDate);
        // Assert that the calculated expiry date matches the expected date
        assertEquals(expectedExpiryDate, actualExpiryDate, "The expiry date should be the next Tuesday.");
    }
}