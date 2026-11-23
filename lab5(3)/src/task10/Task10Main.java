package task10;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Task10Main{
    private static class Course{
        private final String id ;
        private String title;
        public Course(String id, String title){
            this.id = Objects.requireNonNull(id);
            this.title = Objects.requireNonNull(title);
        }
        public void courseRename(String newTitle){
            title = Objects.requireNonNull(newTitle);
        }
        @Override 
        public boolean equals(Object other){
            if (this == other) return true;
            if (!(other instanceof Course course)) return false;
            return Objects.equals(this.id , course.id);
        }
        @Override
        public int hashCode(){
            return Objects.hashCode(this.id);
        }
        public String id(){ return id;}
    }
    private static class MutableKeyCourse{
            private final String id ;
            private String title;
            public MutableKeyCourse(String id, String title){
                this.id = Objects.requireNonNull(id);
                this.title = Objects.requireNonNull(title);
            }
            public void courseRename(String newTitle){
                title = Objects.requireNonNull(newTitle);
            }
            @Override 
            public boolean equals(Object other){
                if (this == other) return true;
                if (!(other instanceof MutableKeyCourse course)) return false;
                return Objects.equals(this.id, course.id) 
                    && Objects.equals(this.title, course.title);
            }
            @Override
            public int hashCode(){
                return Objects.hash(this.id, this.title);
            }
            public String id(){ return id;}
        }
    
    public static void main(String[] args){
        Course course1 = new Course("JAVA-101", "Основы java");
        Map<Course, Integer> courseMap = new HashMap<>();
        Set<Course> courseSet = new HashSet<>();
        courseSet.add(course1); courseMap.put(course1, 12);
        System.out.println("До переименования: " + course1.title);
        System.out.println("HashSet.contains(course1): " + courseSet.contains(course1));
        System.out.println("HashMap.get(course1): " + courseMap.get(course1));

        course1.courseRename("Основы НОВОЙ java");
        System.out.println("\nПосле переименования: " + course1.title);
        System.out.println("HashSet.contains(course1): " + courseSet.contains(course1));
        System.out.println("HashMap.get(course1): " + courseMap.get(course1));

        MutableKeyCourse errorCourse = new MutableKeyCourse("DB-202", "Основы баз данных");
        Map<MutableKeyCourse, Integer> courseErrorMap = new HashMap<>();
        Set<MutableKeyCourse> courseErrorSet = new HashSet<>();
        courseErrorSet.add(errorCourse); courseErrorMap.put(errorCourse, 12);
        System.out.println("\nДо переименования: " + errorCourse.title);
        System.out.println("Хеш ключа: " + errorCourse.hashCode());
        System.out.println("HashSet.contains(errorCourse): " + courseErrorSet.contains(errorCourse));
        System.out.println("HashMap.get(errorCourse): " + courseErrorMap.get(errorCourse));

        errorCourse.courseRename("Продвинутое изучение баз данных");
        System.out.println("\nПосле переименования: " + errorCourse.title);
        System.out.println("Хеш ключа: " + errorCourse.hashCode());
        System.out.println("HashSet.contains(errorCourse): " + courseErrorSet.contains(errorCourse));
        System.out.println("HashMap.get(errorCourse): " + courseErrorMap.get(errorCourse));
        System.out.println("Размер HashSet: " + courseErrorSet.size());
        System.out.println("Размер HashMap: " + courseErrorMap.size());


    }
}
