package com.pos.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Tiện ích làm tròn (BigDecimal HALF_UP) và định dạng tiền tệ.
 */
public final class MoneyFormatter {

    private static final int DEFAULT_SCALE = 2;
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
    private static final DecimalFormat VND_FORMAT;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.forLanguageTag("vi-VN"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        VND_FORMAT = new DecimalFormat("#,##0", symbols);
    }

    private MoneyFormatter() {
    }

    public static BigDecimal round(BigDecimal value) {
        if (value == null) {
            return BigDecimal.ZERO.setScale(DEFAULT_SCALE, RoundingMode.HALF_UP);
        }
        return value.setScale(DEFAULT_SCALE, RoundingMode.HALF_UP);
    }

    public static BigDecimal percentOf(BigDecimal amount, BigDecimal percent) {
        return round(amount)
                .multiply(round(percent))
                .divide(ONE_HUNDRED, DEFAULT_SCALE, RoundingMode.HALF_UP);
    }

    public static String formatVnd(BigDecimal amount) {
        return VND_FORMAT.format(round(amount)) + " đ";
    }
}
