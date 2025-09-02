package com.hotel.avoris.utils;

import com.hotel.avoris.exception.InvalidDateFormatException;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DateUtils {
    private static DateFormat sourceFormat = new SimpleDateFormat("dd/MM/yyyy");

    public static boolean isValidDateFormat(String date) {
        try {
            sourceFormat.parse(date);
        } catch (ParseException e) {
            throw new InvalidDateFormatException("Date format must be \"dd/MM/yyyy\"");
        }

        return true;
    }

}
