package task15;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.util.Currency;
import java.util.List;

public class Task15Main {
    public static void main(String[] args) {
        ZoneId berlin = ZoneId.of("Europe/Berlin");
        ZoneId novosibirsk = ZoneId.of("Asia/Novosibirsk");
        ZoneId newYork = ZoneId.of("America/New_York");
        LocalDate firstDate = LocalDate.of(2024, 2, 29);
        List<WebinarSchedule.Session> sessions = WebinarSchedule.plan(firstDate, LocalTime.of(18, 0),
                berlin, 6, Period.ofWeeks(1), Duration.ofMinutes(90));

        System.out.println("Расписание: Берлин | Новосибирск | Нью-Йорк");
        for (WebinarSchedule.Session session : sessions) {
            Instant start = session.start().toInstant();
            System.out.printf("%s | %s | %s%n", session.start(), start.atZone(novosibirsk), start.atZone(newYork));
            verify(Duration.between(start, session.end().toInstant()).equals(Duration.ofMinutes(90)),
                    "Длительность занятия должна быть ровно 90 минут");
        }
        verify(sessions.getFirst().start().toLocalDate().equals(firstDate), "Первое занятие должно быть 29 февраля");

        WebinarSchedule.Session beforeDst = sessions.get(4);
        WebinarSchedule.Session afterDst = sessions.get(5);
        long hours = Duration.between(beforeDst.start().toInstant(), afterDst.start().toInstant()).toHours();
        verify(beforeDst.start().toLocalTime().equals(afterDst.start().toLocalTime()) && hours == 167,
                "Через перевод часов недельный интервал должен составить 167 часов");
        System.out.println("После перехода DST время в Берлине осталось 18:00; между занятиями прошло " + hours + " ч.");
        verifyRejected("Весенний пропуск", () ->
                WebinarSchedule.resolveStart(LocalDateTime.of(2024, 3, 31, 2, 30), berlin));
        verifyRejected("Осенний повтор", () ->
                WebinarSchedule.resolveStart(LocalDateTime.of(2024, 10, 27, 2, 30), berlin));

        Currency usd = Currency.getInstance("USD");
        Currency eur = Currency.getInstance("EUR");
        RoundingMode mode = RoundingMode.HALF_UP;
        Instant deadline = Instant.parse("2024-02-22T17:00:00Z");
        CourseOffering offer = new CourseOffering(sessions, new Money(new BigDecimal("99.99"), usd),
                deadline, new BigDecimal("0.10"));
        Instant beforeDeadline = deadline.minusNanos(1);
        Money earlyPrice = offer.priceAt(beforeDeadline, mode);

        System.out.println();
        showAmount("Цена за наносекунду до дедлайна", earlyPrice, "89.99", usd);
        showAmount("Цена ровно в дедлайн", offer.priceAt(deadline, mode), "99.99", usd);
        showAmount("Цена за наносекунду после дедлайна", offer.priceAt(deadline.plusNanos(1), mode), "99.99", usd);
        verifyRejected("Оплата в EUR для цены в USD", () ->
                offer.purchase(beforeDeadline, new Money(earlyPrice.amount(), eur), mode));

        CourseOffering.Purchase purchase = offer.purchase(beforeDeadline, earlyPrice, mode);
        Instant firstStart = sessions.getFirst().start().toInstant();
        Instant thirdStart = sessions.get(2).start().toInstant();
        Instant lastStart = sessions.getLast().start().toInstant();

        System.out.println();
        showAmount("Возврат до первого занятия (6 из 6)", purchase.refundAt(firstStart.minusNanos(1), mode),
                "89.99", usd);
        showAmount("Возврат в момент начала первого занятия (5 из 6)", purchase.refundAt(firstStart, mode),
                "74.99", usd);
        showAmount("Возврат в момент начала третьего занятия (3 из 6)", purchase.refundAt(thirdStart, mode),
                "45.00", usd);
        showAmount("Возврат в момент начала последнего занятия (0 из 6)", purchase.refundAt(lastStart, mode),
                "0.00", usd);
        System.out.println("Все проверки пройдены.");
    }

    private static void showAmount(String label, Money actual, String expectedAmount, Currency currency) {
        Money expected = new Money(new BigDecimal(expectedAmount), currency);
        verify(actual.equals(expected), label + ": ожидалось " + expected + ", получено " + actual);
        System.out.println(label + ": " + actual);
    }

    private static void verifyRejected(String label, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException e) {
            System.out.println(label + " — отклонено: " + e.getMessage());
            return;
        }
        throw new AssertionError(label + ": ожидалось исключение");
    }

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
