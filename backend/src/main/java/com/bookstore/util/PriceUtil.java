package com.bookstore.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PriceUtil {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private PriceUtil() {
    }

    public static BigDecimal discountedPrice(BigDecimal price, BigDecimal discountPercent) {
        BigDecimal discount = price.multiply(discountPercent).divide(HUNDRED, 2, RoundingMode.HALF_UP);
        return price.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }
}
