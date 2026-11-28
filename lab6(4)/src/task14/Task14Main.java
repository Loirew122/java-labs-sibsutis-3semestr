package task14;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import java.util.Objects;

public class Task14Main{
    private record Money(BigDecimal  amount, Currency currency){
        Money{
            Objects.requireNonNull(amount);
            Objects.requireNonNull(currency);
            amount = amount.setScale(currency.getDefaultFractionDigits(), RoundingMode.UNNECESSARY);
        }
        Money add(Money other) {
            requireSameCurrency(other);
            BigDecimal resultAmount = amount.add(other.amount);
            return new Money(resultAmount, currency);
        }

        Money subtract(Money other) {
            requireSameCurrency(other);
            BigDecimal resultAmount = amount.subtract(other.amount);
            return new Money(resultAmount, currency);
        }

        private void requireSameCurrency(Money other) {
            if (!currency.equals(other.currency)) {
                throw new IllegalArgumentException("Валюты не совпадают: " + currency + " и " + other.currency);
            }
        }

        // percent задаёт процент целиком: 10 означает 10%; mode задаёт округление результата.
        Money percentage(BigDecimal percent, RoundingMode mode){
            // Множитель для расчёта процента: из 10 получаем 0.10.
            BigDecimal factor = percent.movePointLeft(2);
            // Сумма процента до округления.
            BigDecimal rawAmount = amount.multiply(factor);
            // Сумма процента в масштабе валюты.
            BigDecimal roundedAmount = rawAmount.setScale(currency.getDefaultFractionDigits(), mode);
            return new Money(roundedAmount, currency);
        }
        List<Money> allocate(int parts){
            if (parts<=0) throw new IllegalArgumentException();
            // Количество дробных знаков у валюты.
            int scale = currency.getDefaultFractionDigits();
            // Количество частей в формате BigDecimal для деления.
            BigDecimal divisor = BigDecimal.valueOf(parts);
            // Базовая сумма одной части без учёта остатка.
            BigDecimal baseShare = amount.divide(divisor, scale, RoundingMode.DOWN);
            // Сумма всех базовых частей до поправки.
            BigDecimal allocated = baseShare.multiply(divisor);
            // Сумма, которую ещё нужно распределить.
            BigDecimal remainder = amount.subtract(allocated);
            // Минимальная единица валюты, например 0.01 для USD.
            BigDecimal unit = BigDecimal.ONE.movePointLeft(scale);

            List<Money> list = new ArrayList<>();
            for (int i = 0; i<parts; i++) {
                // Сумма текущей части; на каждой итерации начинается с базовой.
                BigDecimal share = baseShare;
                if (remainder.compareTo(BigDecimal.ZERO) > 0) {
                    share = share.add(unit);
                    remainder = remainder.subtract(unit);
                } else if (remainder.compareTo(BigDecimal.ZERO) < 0) {
                    share = share.subtract(unit);
                    remainder = remainder.add(unit);
                }
                list.add(new Money(share, currency));
            }
            return list;
    }
    }

    public static void main(String[] args) {
        Currency usd = Currency.getInstance("USD");
        Currency eur = Currency.getInstance("EUR");
        Money original = new Money(new BigDecimal("10.00"), usd);
        Money threeDollars = new Money(new BigDecimal("3.00"), usd);
        Money tenEuros = new Money(new BigDecimal("10.00"), eur);

        System.out.println("10.00 USD + 3.00 USD: " + original.add(threeDollars));
        System.out.println("10.00 USD - 3.00 USD: " + original.subtract(threeDollars));
        System.out.println("Исходная сумма после операций: " + original);

        try {
            original.add(tenEuros);
        } catch (IllegalArgumentException e) {
            System.out.println("Сложение USD и EUR отклонено: " + e.getMessage());
        }
        try {
            original.subtract(tenEuros);
        } catch (IllegalArgumentException e) {
            System.out.println("Вычитание EUR из USD отклонено: " + e.getMessage());
        }

        Money sameAmount = new Money(new BigDecimal("10"), usd);
        System.out.println("10 USD и 10.00 USD равны: " + original.equals(sameAmount));
        System.out.println("10.00 USD и 10.00 EUR равны: " + original.equals(tenEuros));

        Money price = new Money(new BigDecimal("19.99"), usd);
        System.out.println("10% от 19.99 USD (HALF_UP): " + price.percentage(BigDecimal.TEN, RoundingMode.HALF_UP));

        List<Money> shares = original.allocate(3);
        Money total = new Money(BigDecimal.ZERO, usd);
        for (Money share : shares) {
            total = total.add(share);
        }
        System.out.println("10.00 USD на три части: " + shares);
        System.out.println("Сумма частей: " + total);
    }

}
