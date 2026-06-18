package id.ac.pppl.testing.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TestData {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    private TestData() {
    }

    public static String unique(String prefix) {
        return prefix + " " + LocalDateTime.now().format(FORMATTER);
    }

    public static String repeat(String value, int count) {
        return value.repeat(Math.max(0, count));
    }
}
