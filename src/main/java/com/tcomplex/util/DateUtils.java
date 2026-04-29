package com.tcomplex.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static LocalDate parseDate(String dateStr) throws DateTimeParseException {
        return LocalDate.parse(dateStr, FORMATTER);
    }

    public static boolean isAtLeastSixMonthsLater(LocalDate start, LocalDate end) {
        return start.plusMonths(6).isBefore(end) || start.plusMonths(6).isEqual(end);
    }
}