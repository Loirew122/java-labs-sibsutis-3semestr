package task1;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
public final class Task1Main{
    private static <T> void arrayToString(List<T> arr){
        System.out.print("[ ");
        for(T item : arr){
            System.out.print(item + " ");
        }
        System.out.println(" ]");
    }
    private static List<String> findDuplicate(List<String> arr){
        List<String> duplicateList = new ArrayList<>();
        for (int i = 0; i<arr.size(); i++){
            String currentElement = arr.get(i);
            for (int j = i + 1 ; j<arr.size(); j++){
                if (currentElement.equals(arr.get(j))){
                    if (!duplicateList.contains(currentElement)){
                        duplicateList.add(currentElement);
                    }
                }
            }
        }
        return duplicateList;
    }
    private static long sumByIndex(List<Integer> list){
        long sum = 0;
        for(int i =0; i<list.size(); i++) sum +=list.get(i);
        return sum;

    }
    private static long sumByIteration(List<Integer> list){
        long sum = 0;
        for(Integer value : list ) sum +=value;
        return sum;

    }
    private static final int ELEMENT_COUNT = 20_000;
    public static void main(String[] args) {
        List<String> arrList = new ArrayList<>();
        arrList.add("reg101");
        arrList.add("reg102");
        arrList.add("reg103");
        arrList.add("reg102");
        arrList.add("reg104");
        arrayToString(arrList);
        arrList.add(2, "reg105");
        arrayToString(arrList);
        boolean removed = arrList.remove("reg103");
        System.out.print("remove \"reg103\" : " + removed + ". Array : "); arrayToString(arrList);
        arrayToString(findDuplicate(arrList));

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        for (int i =0; i<ELEMENT_COUNT; i++){
            arrayList.add(i);
            linkedList.add(i);
        }
        // прогрев jvm 
        sumByIndex(arrayList);
        sumByIndex(linkedList);
        sumByIteration(arrayList);
        sumByIteration(linkedList);

        long t = System.nanoTime();
        long checkSumArrayList = sumByIndex(arrayList);
        long subByIndexArrayListTime = System.nanoTime() - t;
        t = System.nanoTime();
        long checkSumLinkedList = sumByIndex(linkedList);
        long subByIndexLinkedListTime = System.nanoTime() - t; 
        System.out.println(String.format("sumByIndex  - ArrayList : %dns with sum : %d, LinkedList : %dns with sum %d.",
        subByIndexArrayListTime,checkSumArrayList,  subByIndexLinkedListTime, checkSumLinkedList)); 

        t = System.nanoTime();
        long checkSumByIterationArrayList = sumByIteration(arrayList);
        long subByIterationArrayListTime = System.nanoTime() - t;
        t = System.nanoTime();
        long checkSumByIterationLinkedList = sumByIteration(linkedList);
        long subByIterationLinkedListTime = System.nanoTime() - t; 
        System.out.println(String.format("sumByIteration - ArrayList : %dns with sum : %d, LinkedList : %dns with sum %d.",
        subByIterationArrayListTime, checkSumByIterationArrayList,  subByIterationLinkedListTime, checkSumByIterationLinkedList)); 

    }

}

/*
При чтении одного элемента по индексу ArrayList выполняет операцию за O(1),
поэтому полный индексный обход занимает O(n). LinkedList для каждого get(i)
проходит по цепочке узлов за O(n), из-за чего полный индексный обход имеет
сложность O(n^2). Полученные измерения подтверждают эту разницу.

При последовательном обходе обе реализации проходят каждый элемент один раз,
поэтому имеют сложность O(n). Разница во времени одного запуска зависит от JIT,
сборщика мусора и нагрузки операционной системы. Такое измерение показывает
общую тенденцию, но не является полноценным микробенчмарком.

Для хранения регистраций выбран ArrayList: он сохраняет порядок и дубликаты,
быстро читает элементы по индексу и имеет меньшие накладные расходы. Вставка и
удаление по индексу у обеих реализаций в данном сценарии требуют O(n): ArrayList
сдвигает элементы, а LinkedList сначала ищет нужный узел.
*/
