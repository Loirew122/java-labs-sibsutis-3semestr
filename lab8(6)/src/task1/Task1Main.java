package task1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Task1Main{

    private enum Level{
        BEGINNER, INTERMEDIATE, ADVANCED
    }
    // Comparator инструкция как сраниваить 2 курса между собой
    // сначала сравниваются уровни(enum сравнивается в порядке в котором объявлены
    // после по длительности и по коду
    static final Comparator<Course> COMPARE = Comparator.comparing(Course::level).
            thenComparingInt(Course::duration).thenComparing(Course::code);
    private record Course(String code, Level level, int duration){}
    public static void main(String[] args) {
        List<Course> courseCatalog = List.of(
                new Course("JAVA-201", Level.INTERMEDIATE, 30),
                new Course("JAVA-103", Level.BEGINNER, 90),
                new Course("JAVA-101", Level.BEGINNER, 60),
                new Course("JAVA-102", Level.BEGINNER, 60),
                new Course("JAVA-303", Level.ADVANCED, 90)

        );
        // reversed() возвращает обратное представление исходного списка не создавая копию в памяти
        List<Course > reversedCatalog = courseCatalog.reversed();
        // steam().sorted() позволяет отсортировать данные по критерию COMPARE
        List<Course> firstSorted = courseCatalog.stream().sorted(COMPARE).toList();
        List<Course> secondSorted = reversedCatalog.stream().sorted(COMPARE).toList();

        System.out.println("1 catalog : " + courseCatalog);
        System.out.println("2 reversed : " + reversedCatalog);
        System.out.println("3 catalog sorted : " + firstSorted);
        System.out.println("4 reversed sorted : " + secondSorted);



    }
}
