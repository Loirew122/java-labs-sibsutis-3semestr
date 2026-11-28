package task9;

import java.time.Duration;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Task9Main{
    public static void main(String[] args) {
        ZonedDateTime start = ZonedDateTime.of(2024, 3, 30, 12, 0, 0, 0, ZoneId.of("Europe/Dublin"));
        ZonedDateTime date1 = start.plus(Duration.ofHours(24));
        ZonedDateTime date2 = start.plus(Period.ofDays(1));

        System.out.println("Исходный момент: " + start);
        System.out.printf("Period (1 календарный день): %s; прошло %d ч.%n",
                date2, Duration.between(start, date2).toHours());
        System.out.printf("Duration (24 часа): %s; прошло %d ч.%n",
                date1, Duration.between(start, date1).toHours());
    }
}
