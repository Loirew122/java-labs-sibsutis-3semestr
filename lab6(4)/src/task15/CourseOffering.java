package task15;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

record CourseOffering(List<WebinarSchedule.Session> sessions, Money regularPrice,
        Instant earlyBirdDeadline, BigDecimal earlyBirdRate) {
    CourseOffering {
        sessions = List.copyOf(sessions);
        Objects.requireNonNull(earlyBirdDeadline);
        if (sessions.isEmpty() || regularPrice.amount().signum() < 0
                || earlyBirdRate.signum() < 0 || earlyBirdRate.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Нужны занятия, неотрицательная цена и скидка от 0 до 1");
        }
    }

    Money priceAt(Instant purchaseTime, RoundingMode mode) {
        if (purchaseTime.isBefore(earlyBirdDeadline)) {
            return regularPrice.multiply(BigDecimal.ONE.subtract(earlyBirdRate), mode);
        }
        return regularPrice;
    }

    Purchase purchase(Instant purchaseTime, Money payment, RoundingMode mode) {
        Money price = priceAt(purchaseTime, mode);
        if (!price.currency().equals(payment.currency())) {
            throw new IllegalArgumentException("Валюты не совпадают: " + price.currency() + " и " + payment.currency());
        }
        if (!price.equals(payment)) {
            throw new IllegalArgumentException("Ожидался платёж " + price + ", получен " + payment);
        }
        return new Purchase(payment, purchaseTime);
    }

    final class Purchase {
        private final Money paid;
        private final Instant purchasedAt;

        private Purchase(Money paid, Instant purchasedAt) {
            this.paid = paid;
            this.purchasedAt = purchasedAt;
        }

        Money refundAt(Instant refundTime, RoundingMode mode) {
            if (refundTime.isBefore(purchasedAt)) {
                throw new IllegalArgumentException("Нельзя рассчитать возврат до покупки");
            }
            int remaining = 0;
            for (WebinarSchedule.Session session : sessions) {
                // В момент начала занятие уже не считается оставшимся.
                if (session.start().toInstant().isAfter(refundTime)) {
                    remaining++;
                }
            }
            return paid.prorate(remaining, sessions.size(), mode);
        }
    }
}
