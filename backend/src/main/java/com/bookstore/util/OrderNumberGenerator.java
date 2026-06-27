package com.bookstore.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public final class OrderNumberGenerator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private OrderNumberGenerator() {
    }

    public static String generate() {
        int suffix = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "ORD-" + FORMATTER.format(LocalDateTime.now()) + "-" + suffix;
    }
}
