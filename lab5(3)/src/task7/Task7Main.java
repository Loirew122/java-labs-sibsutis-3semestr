package task7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;

public final class Task7Main{
    private static <T> T firstOrThrow(List<T> list){
        if (list.isEmpty()) throw new NoSuchElementException("List is empty!");
        return list.get(0);
    }

    private static <T> void swap(List<T> list, int firstIndex, int secondIndex){
        T temp = list.get(secondIndex);
        list.set(secondIndex, list.get(firstIndex));
        list.set(firstIndex, temp);
    }

    private static <T, K> Map<K, T> indexBy(List<T> list, Function<T, K> keyExtractor){
        Map<K, T> index =  new HashMap<>();
        for (T item : list){
            K key = keyExtractor.apply(item);
            if (index.containsKey(key)) throw new IllegalArgumentException("Key already exists: " + key);
            else index.put(key, item);
        } 
        return index;
    }

    private record Course(String code, String title){}

    public static void main(String[] args) {
        List<Course> coursesCatalog= List.of(new Course("JAVA-101", "Java course"), 
        new Course("DB-202", "Database course"), new Course("ALG-301", "Algorithm course"));
        List<Course> courses = new ArrayList<>(coursesCatalog);
        List<Course> coursesEmpty = new ArrayList<>();
        Course first = firstOrThrow(courses);
        System.out.println("1 courses list, first : " + first.toString());
        try {
            Course empty =  firstOrThrow(coursesEmpty);
        } catch (NoSuchElementException e) {System.out.println("2 empty list : " + e.getMessage());}

        System.out.println("Before the swap : " + courses.toString() );
        swap(courses, 1, 2);
        System.out.println("After the swap : " + courses.toString());

        Map<String, Course> index = indexBy(courses, (item)->item.code());
        System.out.println("Courses map : " + index.toString());
        courses.add(new Course("JAVA-101", "Java second course"));
        try {
            Map<String, Course> indexWithSameKeys = indexBy(courses, (item)->item.code());
        } catch (IllegalArgumentException e) { System.out.println("indexWithSameKeys error : " + e.getMessage());}
    }
}
