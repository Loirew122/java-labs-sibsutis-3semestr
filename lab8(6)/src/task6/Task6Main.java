package task6;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Task6Main{
    private record Course(String code, int duration){}
    private record CourseStatsResult(long count, long sum, int min, int max){}
    private static class StatsAccumulator{
        private long count;
        private long sum;
        private int min = Integer.MAX_VALUE;
        private int max  = Integer.MIN_VALUE;

        long count(){ return count;}
        long sum(){ return sum;}
        int max(){ return max;}
        int min(){ return min;}

        void add(Course course){
            Objects.requireNonNull(course);
            int duration = course.duration();
            count++;
            sum+= duration;
            min = Math.min(min, duration);
            max = Math.max(max, duration);
        }

        StatsAccumulator merge(StatsAccumulator other){
            Objects.requireNonNull(other);
            count+=other.count();
            sum+=other.sum();
            max = Math.max(max, other.max());
            min = Math.min(min, other.min());
            return this;
        }
    }
    // Правило сборки: Collector<входной элемент, накопитель, результат>.
    private static Collector<Course, StatsAccumulator, CourseStatsResult> durationStatsCollector(){
        // 1 — создать накопитель, 2 — добавить курс, 3 — объединить накопители, 4 — вернуть результат.
        return Collector.of(StatsAccumulator::new, StatsAccumulator::add, StatsAccumulator::merge,
                stats -> new CourseStatsResult(stats.count(), stats.sum(), stats.min(), stats.max()));
    }


    public static void main(String[] args) {
        List<Course> courseCatalog = List.of(
                new Course("JAVA-101", 30), new Course("DB-202", 90),
                new Course("ALG-303", 45));
        // Запуск на обычном потоке.
        CourseStatsResult collect1  = courseCatalog.stream().collect(durationStatsCollector());
        // Запуск на параллельном потоке.
        CourseStatsResult collect2 = courseCatalog.parallelStream().collect(durationStatsCollector());
        // Collectors.summarizingInt() накапливает статистику; collect() возвращает IntSummaryStatistics.
        IntSummaryStatistics collect3 = courseCatalog.stream().collect(Collectors.summarizingInt(Course::duration));
        CourseStatsResult expected = new CourseStatsResult(collect3.getCount(), collect3.getSum(),
                collect3.getMin(), collect3.getMax());
        System.out.println("1 : " + collect1);
        System.out.println("2 : " + collect2);
        System.out.println("3 : " + collect3);
        System.out.println("equals : " + (collect1.equals(expected) && collect2.equals(expected)));
    }
}
