package task13;

import java.util.List;

public class Task13Main{
    record Tag(String value){}
    record CourseId(String value){}
    public static void main(String[] args) {
        CourseTagIndex courses = new CourseTagIndex();
        CourseId javaId = new CourseId("JAVA-101");
        CourseId algId = new CourseId("ALG-301");
        List<Tag> tags = List.of(new Tag("java"), new Tag("oop"), new Tag("intro"));

        for (Tag tag : tags) courses.add(tag, javaId);
        courses.add(tags.get(0), algId);

        System.out.println("До удаления:");
        System.out.println("Курсы с тегами java и oop: " + courses.found(List.of(tags.get(0), tags.get(1))));
        System.out.println("Курсы с тегом java: " + courses.found(List.of(tags.get(0))));

        courses.remove(javaId);
        System.out.println("\nПосле удаления " + javaId.value() + ":");
        System.out.println("Курсы с тегом java: " + courses.found(List.of(tags.get(0))));
        System.out.println("Курсы с тегами java и intro: " + courses.found(List.of(tags.get(0), tags.get(2))));


        
    }
}
