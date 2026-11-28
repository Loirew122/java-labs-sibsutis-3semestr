package task15;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

record Money(BigDecimal amount, Currency currency) {
    Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
        if (currency.getDefaultFractionDigits() < 0) {
            throw new IllegalArgumentException("Для валюты не задан денежный масштаб: " + currency);
        }
        amount = amount.setScale(currency.getDefaultFractionDigits(), RoundingMode.UNNECESSARY);
    }

    Money multiply(BigDecimal factor, RoundingMode mode) {
        BigDecimal rounded = amount.multiply(factor).setScale(amount.scale(), mode);
        return new Money(rounded, currency);
    }

    Money prorate(int remaining, int total, RoundingMode mode) {
        // Округляем итоговую сумму, а не промежуточную долю занятий.
        BigDecimal prorated = amount.multiply(BigDecimal.valueOf(remaining))
                .divide(BigDecimal.valueOf(total), amount.scale(), mode);
        return new Money(prorated, currency);
    }

    @Override
    public String toString() {
        return amount.toPlainString() + " " + currency.getCurrencyCode();
    }
}
