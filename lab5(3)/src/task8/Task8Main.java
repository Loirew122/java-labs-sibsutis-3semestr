package task8;
import java.util.Iterator;
import java.util.List;

public class Task8Main{
    private static <T extends Comparable<? super T>> T max1(List<T> list){
        T max = list.get(0);
        for (int i = 1; i<list.size(); i++){
            T cur = list.get(i);
             if (cur.compareTo(max) > 0) max = cur;
        }
        return max;
    }

    /*
    Запись T extends Comparable<? super T> гарантирует, что объект типа T умеет принимать другой T в compareTo
     если класс реалзует Comparable то в далнейшем другие методы (сортировки и тд ) знают по какому условию сравнивать
    */
    private static <T extends Comparable<? super T>> T max2(List<T> list){
        Iterator<T> iterator = list.iterator();
        T max = iterator.next();
        while(iterator.hasNext()){
            T cur = iterator.next();
            if (cur.compareTo(max) > 0) max = cur;
        }
        return max;
    }
    private record CourseLevel(int value) implements Comparable<CourseLevel>{
        public int compareTo(CourseLevel other){
            return Integer.compare(this.value, other.value);
        }
    }


    public static void main(String[] args){
        List<String> courseCatalog = List.of("JAVA-101" , "DB-202", "ALG-301");
        List<Integer> numberCatalog = List.of(-7, -9, -2);
        List<CourseLevel> levels = List.of(new CourseLevel(5), new CourseLevel(2), new CourseLevel(3));
        System.out.println("courses max : " + max1(courseCatalog));
        System.out.println("numbers max : " + max2(numberCatalog));
        System.out.println("levels max : " + max1(levels));

    }
}