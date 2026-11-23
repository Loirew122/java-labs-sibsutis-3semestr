package task9;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public class Task9Main{
    private static void  printCourses(List<Course> list){
        for (Course cur : list){
            System.out.print(cur.code() + ", ");
        }
    }
    private static class Course{
        private String code;
        public Course(String code){
            this.code = Objects.requireNonNull(code);
        }
        public String code(){ return code;}
    }
    private static class OnlineCourse extends Course{
        public OnlineCourse(String code){
            super(Objects.requireNonNull(code));
        }
    }
    private static <T> void copy(List<? extends T> source, List<? super T> destination){
        for (T element : source){
            destination.add(element);
        }
    }
    public static void main(String[] args){
        List<OnlineCourse> onlineCourses = List.of(new OnlineCourse("JAVA-101"), new OnlineCourse("DB-202"));
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("ALG-301"));
        copy(onlineCourses, courses);
        System.out.print("Courses : "); printCourses(courses);
        
    }
}
/*
 почему нельзя добавлять конкретный объект в `List<? extends Course>` и что разрешено читать из `List<? super Course>`
 нельзя добавить конкретный объект потому что у списка есть контректный тип элементов но мы не знаем какой
 это может быть любой объект(в нашем случаи List<Course> или List<OnlineCourse>)

 читать элемент можно только как Object без проверки типа тк компилятор не может обещать 
 что прочитанный элемент окажется Course 
 */