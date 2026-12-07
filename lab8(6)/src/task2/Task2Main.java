package task2;

import java.util.*;
import java.util.stream.Collectors;

public class Task2Main{

    private record Module(String topic){}
    private record Course(String code, List<Module> moduleList){}
    private record TopicCourse(String topic, String courseCode){}

    private static String normalizeTopic(String topic){
        Objects.requireNonNull(topic);
        return topic.strip().replaceAll("\\p{javaWhitespace}+", " ")
                .toLowerCase(Locale.ROOT);
    }

    public static void main(String[] args) {
        List<Course> courseCatalog = List.of(
                new Course("JAVA-101", List.of(new Module(" Streams "),
                        new Module("STREAMS"), new Module(" Java Core "))),
                new Course("JAVA-201", List.of(new Module("streams"),
                        new Module("Collections"), new Module("java core"))),
                new Course("JAVA-301", List.of())
        );

        /* Создание мапы с ключом «топик» и элементом «множество курсов».
        flatMap() преобразует каждый элемент исходного потока в отдельный поток и объединяет их в один плоский поток.
        course.moduleList().stream() — для текущего курса берём список модулей и запускаем map.
        map() берёт элемент из потока, превращает его во что-то другое (TopicCourse) по правилу и кладёт обратно в поток.
        Результат flatMap:
                ("streams",     "JAVA-101")   // из " Streams "
                ("streams",     "JAVA-101")   // из "STREAMS"
                ("java core",   "JAVA-101")   // из " Java Core "
                ("streams",     "JAVA-201")
                ("collections", "JAVA-201")   // из "Collections"
                ("java core",   "JAVA-201")

        collect() — преобразовать поток в обычный результат.
        groupingBy() — способ разложить элементы потока по группам.
        1-й параметр — как подписывать папки (в нашем случае это topic: если есть топик, то он отправится в эту группу).
        2-й параметр — что положить внутрь.
        */
        Map<String , Set<String>> coursesByTopic = courseCatalog.stream()
                .flatMap(course->course.moduleList().stream()
                        .map(module-> new TopicCourse(normalizeTopic(module.topic()), course.code())))
                        .collect(Collectors.groupingBy(TopicCourse::topic, Collectors
                                .mapping(TopicCourse::courseCode, Collectors.toSet())));

        Set<String> uniqueTopics = coursesByTopic.keySet();

        System.out.println("1 - Темы: " + uniqueTopics);
        System.out.println("2 - Курсы по темам: " + coursesByTopic);
    }
}
