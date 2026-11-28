package task8;

import java.time.LocalDate;

public class Task8Main {
    public static void main(String[] args) {
        LocalDate courseStart = LocalDate.of(2024, 2, 26);
        int[] moduleDays = {5, 7, 3};
        LocalDate moduleStart = courseStart;

        for (int i = 0; i < moduleDays.length; i++) {
            // День начала входит в длительность модуля.
            LocalDate moduleEnd = moduleStart.plusDays(moduleDays[i] - 1);
            System.out.printf("Модуль %d: %s — %s (%d дн.)%n",
                    i + 1, moduleStart, moduleEnd, moduleDays[i]);
            moduleStart = moduleEnd.plusDays(1);
        }

        // После цикла moduleStart указывает на день после окончания курса.
        LocalDate lastStudyDay = moduleStart.minusDays(1);
        LocalDate leapDay = LocalDate.of(2024, 2, 29);
        boolean includesLeapDay = !leapDay.isBefore(courseStart) && !leapDay.isAfter(lastStudyDay);

        System.out.println();
        System.out.println("Исходная дата начала курса: " + courseStart);
        System.out.println("Последний учебный день: " + lastStudyDay);
        System.out.println("Год начала курса високосный: " + (courseStart.isLeapYear() ? "да" : "нет"));
        System.out.println("29 февраля входит в расписание: " + (includesLeapDay ? "да" : "нет"));
    }
}
