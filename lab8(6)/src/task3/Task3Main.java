package task3;

import java.util.List;
import java.util.Objects;

public class Task3Main{

    private record Course(String code, int duration){}
    private record CourseStats(int count, int totalDuration){
        private CourseStats combine(CourseStats other){
            Objects.requireNonNull(other);
            return new CourseStats(count + other.count, totalDuration + other.totalDuration);
        }

    }

    public static void main(String[] args) {
        List<Course> courseCatalog = List.of(new Course("JAVA-101", 30),
                new Course("JAVA-102", 60), new Course("JAVA-103", 90));

        // reduce() - сворачивает все элементы потока в единственное значение
        int totalDuration = courseCatalog.stream().mapToInt(Course::duration).reduce(0, Integer::sum);
        CourseStats courseStats = courseCatalog.stream()
                .map((course)-> new CourseStats(1, course.duration()))
                .reduce(new CourseStats(0, 0), CourseStats::combine);

        int wrongTotal = courseCatalog.stream().mapToInt(Course::duration).reduce(10, Integer::sum);

        System.out.println("1 totalDuration : " + totalDuration );
        System.out.println("2 courseStats : " + courseStats);
        System.out.println("3 wrong total(incorrect identity(10)) : " + wrongTotal);
    }
}
