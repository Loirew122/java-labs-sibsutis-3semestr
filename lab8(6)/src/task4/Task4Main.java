package task4;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task4Main{
    private enum Level{
        BEGINNER, INTERMEDIATE, ADVANCED
    }
    private record Course(String code, Level level, int duration){}
    private record LevelSummary(long count, double averageDuration){}
    public static void main(String[] args) {
        List<Course> courseCatalog = List.of(new Course("JAVA-101", Level.BEGINNER, 30),
                new Course("JAVA-201", Level.INTERMEDIATE, 90),
                new Course("JAVA-102", Level.BEGINNER, 45),
                new Course("JAVA-301", Level.ADVANCED, 120));
        /*
        collect() - собирает элементы в готовый результат
        шаг 1 : поделить на группы с помощью метода Collectors.groupingBy()
        шаг 2 : получить stats с помощью Collectors.summarizingInt(), который суммировал duration
        шаг 3 : превратили статистику в объект ( stats ( Collectors.summarizingInt()) , создание объекта из stats)
        */
        Map<Level, LevelSummary> summaryByLevel = courseCatalog.stream().collect(Collectors.groupingBy(Course::level,
                Collectors.collectingAndThen(Collectors.summarizingInt(Course::duration),
                        stats->new LevelSummary(stats.getCount(), stats.getAverage()))));

        System.out.println("summaryByLevel : " + summaryByLevel);
    }
}
