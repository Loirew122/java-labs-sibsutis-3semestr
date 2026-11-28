package task12;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.zone.ZoneRules;
import java.util.List;
// тут в германии не существовало времени изза перевода стрелок (*15) кейс об этом
public class Task12Main{

    public static void main(String[] args) {
        ZoneId zone = ZoneId.of("Europe/Berlin");
        //LocalDateTime requestedTime = LocalDateTime.of(2024, 3, 31, 1, 30);
        LocalDateTime requestedTime = LocalDateTime.of(2024, 3, 31, 2, 30);
        ZonedDateTime resolvedTime = requestedTime.atZone(zone);
        System.out.println("requested : " + requestedTime + ", final time : " + resolvedTime);

        ZonedDateTime beforeGap = LocalDateTime.of(2024, 3, 31, 1, 30).atZone(zone);
        ZonedDateTime afterHour = beforeGap.plusHours(1);
        ZonedDateTime afterDay = beforeGap.plusDays(1);
        System.out.println("Исходное время перед переводом часов: " + beforeGap);
        System.out.println("Через один час: " + afterHour);
        System.out.println("Через один календарный день: " + afterDay);

        ZoneRules rules = zone.getRules();
        System.out.println("Правила зоны " + zone + ": " + rules);
        List<ZoneOffset> offset = rules.getValidOffsets(requestedTime);
        if (offset.isEmpty()) System.out.println("Время 02:30 не существует в зоне Europe/Berlin — укажите другое время");
        else System.out.println("Время существует!");
    }
}
