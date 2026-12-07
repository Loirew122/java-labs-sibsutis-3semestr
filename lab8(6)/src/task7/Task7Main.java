package task7;

import java.util.*;
import java.util.stream.Stream;

public class Task7Main{
    private enum Level{
        BEGINNER, INTERMEDIATE, ADVANCED
    }
    private record EnrollementEvent(long id, String studentId, String courseCode, boolean complete){}

    private record CourseSummary(String courseCode, long total, long complete, double commpletionRate){}

    private record Anomaly(long idEvent, String reason){}

    private record Result(List<String> uniqueStudents, List<CourseSummary> courseSummaries,
                          List<CourseSummary> top3, Map<Level, Long> enrollementsByLevel,
                          List<Anomaly> anomalies){}
    private static class CourseCounters{
        private long total = 0;
        private long completed = 0;

        void addTotal(){
            total++;
        }
        void addCompleted(){
            completed++;
        }
        long total(){ return total;}
        long completed(){ return completed;}

    }
    private static Result buildResult(Stream<EnrollementEvent> events, Map<String, Level> catalog){
        Set<String> students = new HashSet<>();
        Map<String, CourseCounters> map = new HashMap<>();
        EnumMap<Level, Long> levels = new EnumMap<>(Level.class);
        List<Anomaly> anomalies = new ArrayList<>();

        Iterator<EnrollementEvent> iterator = events.iterator();
        while(iterator.hasNext()){
            EnrollementEvent event = iterator.next();

            if (event.studentId() == null ||  event.studentId.isBlank()){
                anomalies.add(new Anomaly(event.id(), "invalid student id"));
                continue;
            }
            if (event.courseCode() == null ||  event.courseCode().isBlank()){
                anomalies.add(new Anomaly(event.id(), "invalid course code"));
                continue;
            }
            Level level = catalog.get(event.courseCode());
            if (level == null) {
                anomalies.add(new Anomaly(event.id(), "level is null"));
                continue;
            }
            students.add(event.studentId());
            CourseCounters counters = map.computeIfAbsent(event.courseCode(), code-> new CourseCounters());
            counters.addTotal();
            if (event.complete()) counters.addCompleted();
            levels.merge(level, 1L, Long::sum);
        }
        List<String> uniqueStudents = students.stream().sorted(Comparator.naturalOrder()).toList();
        List<CourseSummary> courseSummaries = map.entrySet().stream()
                .map((entry)->{
                    CourseCounters counters = entry.getValue();
                    long total = counters.total;
                    long completed = counters.completed();
                    double completionRate = (double) completed / total;
                    return new CourseSummary(entry.getKey(), total, completed, completionRate);
                }).sorted(Comparator.comparing(CourseSummary::courseCode)).toList();

        List<CourseSummary> top3 = courseSummaries.stream()
                .sorted(Comparator.comparingDouble(CourseSummary::commpletionRate).reversed()
                        .thenComparing(CourseSummary::courseCode)).limit(3).toList();

        anomalies.sort(Comparator.comparingLong(Anomaly::idEvent).thenComparing(Anomaly::reason));

        return new Result(uniqueStudents, courseSummaries, top3, levels, anomalies);
    }
    public static void main(String[] args) {
        Map<String, Level> catalog = Map.of(
                "A", Level.BEGINNER, "B", Level.BEGINNER,
                "C", Level.INTERMEDIATE, "D", Level.ADVANCED
        );
        List<EnrollementEvent> events = List.of(
                new EnrollementEvent(1, "s1", "A", true),
                new EnrollementEvent(2, "s2", "A", false),
                new EnrollementEvent(3, "s1", "B", true),
                new EnrollementEvent(4, "s3", "C", false),
                new EnrollementEvent(5, "s2", "D", false),
                new EnrollementEvent(6, "s4", "UNKNOWN", true),
                new EnrollementEvent(7, "", "A", true)
        );

        Result result = buildResult(events.stream(), catalog);
        Result reversedResult = buildResult(events.reversed().stream(), catalog);

        System.out.println("1 - Уникальные студенты: " + result.uniqueStudents());
        System.out.println("2 - Статистика по курсам: " + result.courseSummaries());
        System.out.println("3 - Top-3: " + result.top3().stream().map(CourseSummary::courseCode).toList());
        System.out.println("4 - Зачисления по уровню: " + result.enrollementsByLevel());
        System.out.println("5 - Аномалии: " + result.anomalies());
        System.out.println("6 - Отчёты совпадают: " + result.equals(reversedResult));
    }
}
