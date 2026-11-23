package task2;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class Task2Main{
    private static <T> void arrayToString(Collection<T> arr){
        System.out.print("[ ");
        for(T item : arr){
            System.out.print(item + " ");
        }
        System.out.println(" ]");
    }


    public static void main(String[] args){
        List<CourseCode> courseCodes = List.of(new CourseCode("JAVA-101"), new CourseCode("DB-201"),
        new CourseCode("JAVA-101"), new CourseCode("ALG-301"), new CourseCode("DB-201"), new CourseCode("NET-401"));

        Set<CourseCode> uniqueCourseList =  new LinkedHashSet<>(courseCodes);
        CourseCode first = courseCodes.get(0);
        CourseCode duplicate = courseCodes.get(2);
        // показываем что 2 разных объекта но для сет они представляют один код курса 
        System.out.println(String.format("1 один объект : %b. 2 равны по значению : %b. 3 хеш совпадает : %b",
        first == duplicate, first.equals(duplicate), first.hashCode() == duplicate.hashCode()));
        
        boolean duplicateAdded = uniqueCourseList.add(new CourseCode("JAVA-101"));
        System.out.print("Исходный список : "); arrayToString(courseCodes); 
        System.out.print("Множество без дубликатов : "); arrayToString(uniqueCourseList);
        System.out.println("Результат повторного add  : " + duplicateAdded);  
        System.out.println("Размер исходного списка : " + courseCodes.size() +
         "\nРазмер множества : " + uniqueCourseList.size());  
         

        
    }
}

/*
Для удаления дубликатов выбран LinkedHashSet. Как и HashSet, он использует
hashCode для поиска области хранения и equals для окончательной проверки
равенства, поэтому основные операции add, contains и remove в среднем имеют
сложность O(1). В отличие от HashSet, LinkedHashSet дополнительно сохраняет
порядок первого добавления элементов. TreeSet для этой задачи не подходит,
поскольку сортирует элементы и выполняет основные операции за O(log n).

После выполнения задания стало понятно, что Set определяет уникальность не по
ссылкам на объекты, а по согласованной работе equals и hashCode. Если два
CourseCode равны через equals, их hashCode также должны совпадать. Поэтому два
разных объекта с кодом JAVA-101 считаются одним элементом, а повторный add
возвращает false. Поле value сделано final, чтобы равенство и hashCode объекта
не изменялись после помещения в hash-коллекцию.
*/
