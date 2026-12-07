package task5;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Task5Main{
    private record Course(String code, int duration){}
    private static Optional<Course> findLongestCourse(List<Course> courses){
        Objects.requireNonNull(courses);
        return  courses.stream().max(Comparator.comparingInt(Course::duration));
    }
    public static void main(String[] args) {
        List<Course> courseCatalog = List.of(new Course("JAVA-101", 30),
                new Course("JAVA-201", 90),
                new Course("JAVA-102", 45));
        List<Course> emptyCatalog = List.of();

        // Optional — специальный класс-обёртка, который может хранить значение или быть пустым.
        Optional<Course> optionalCourse1 = findLongestCourse(courseCatalog);
        Optional<Course> optionalCourse2 = findLongestCourse(emptyCatalog);
        String optionalString1 = optionalCourse1
                .map(course -> course.code() + " (" + course.duration + ") min").orElse("Курсов нет");
        String optionalString2 = optionalCourse2
                .map(course -> course.code() + " (" + course.duration + ") min").orElse("Курсов нет");
        System.out.println("1 самый длинный курс: " + optionalString1);
        System.out.println("2 пустой каталог: " + optionalString2);

    }
}
