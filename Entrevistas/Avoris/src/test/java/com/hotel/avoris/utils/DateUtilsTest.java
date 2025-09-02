package com.hotel.avoris.utils;

import com.hotel.avoris.exception.InvalidDateFormatException;
import org.junit.jupiter.api.Test;

import static com.hotel.avoris.utils.DateUtils.isValidDateFormat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DateUtilsTest {


    @Test
    void testValidDateFormat() {
        assertTrue(isValidDateFormat("01/01/2024"));
    }

    @Test
    void testInvalidDateFormat() {
        assertThrows(InvalidDateFormatException.class, () -> isValidDateFormat("01-01-2024"));
    }

}