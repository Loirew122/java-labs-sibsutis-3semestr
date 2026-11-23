package task3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class Task3Main{
    private static void addCourse(Map<CourseId, Course> index, Course course) {
    Course existing = index.putIfAbsent(course.id(), course);
    if (existing != null) {
        throw new IllegalArgumentException(
                "Конфликт ID: " + course.id()
                + ". Сохранённый курс: " + existing
                + ". Новый курс: " + course
        );
    }
    System.out.println("Курс добавлен: " + course);
}


    private static void fillingMap(Map<CourseId, Course> index, List<Course> courses){
        for (Course course : courses) {
            addCourse(index, course);
        }
    }

    private static void printCourseMap(Map<CourseId, Course> index){
        for (Map.Entry<CourseId, Course> entry : index.entrySet()){
            CourseId id = entry.getKey();
            Course course = entry.getValue();
            System.out.println(id + " -> " + course);
        }
    }
    public static void main(String[] args){
        // Создаём исходные курсы и строим по ним индекс CourseId -> Course.
        List<Course> courses = List.of(
                new Course(new CourseId("JAVA-101"), "Основы Java"),
                new Course(new CourseId("DB-201"), "Базы данных"),
                new Course(new CourseId("ALG-301"), "Алгоритмы")
        );
        Map<CourseId, Course> index = new HashMap<>();
        fillingMap(index, courses);
        
        // Проверяем, что повторный ID обнаруживается без перезаписи исходного курса.
        Course duplicate = new Course(new CourseId("JAVA-101"), "Другой курс java");
        try {
            addCourse(index, duplicate);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Курс уже существует : " + index.get(new CourseId("JAVA-101")));

        // Сравниваем получение значения через get и проверку ключа через containsKey.
        CourseId existingId = new CourseId("DB-201");
        CourseId missingId = new CourseId("WEB-401");
        System.out.println("\nget существующего ключа: " + index.get(existingId));
        System.out.println("get отсутствующего ключа: " + index.get(missingId));
        System.out.println("containsKey существующего ключа: " + index.containsKey(existingId));
        System.out.println("containsKey отсутствующего ключа: " + index.containsKey(missingId) + "\n");

        // Проверяем успешный и конфликтующий результаты putIfAbsent внутри addCourse.
        try {
            // Отсутствующий ID успешно добавится.
            addCourse(index, new Course(new CourseId("WEB-401"), "Веб-разработка"));

            // Существующий ID должен вызвать конфликт.
            addCourse(index, new Course(new CourseId("DB-201"), "Новые базы данных"));
        } catch (IllegalArgumentException e) {
        System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        // computeIfAbsent создаёт курс один раз, затем возвращает сохранённый объект.
        CourseId networkId = new CourseId("NET-401");
        Course networkCourse = index.computeIfAbsent(networkId, id-> new Course(id, "Компьютерные сети"));
        System.out.println("Успешный computeIfAbsent : " + networkCourse.toString());
        Course sameCourse = index.computeIfAbsent(networkId, id-> new Course(id, "Курс не должен создаться"));
        System.out.println("Повторный computeIfAbsent вернул существующий курс: " + sameCourse.toString() + "\n");

        // Порядок вывода записей HashMap не гарантирован.
        printCourseMap(index);

    }
}
