package task2;
public class Task2Main{
    public static void main(String[] args) {
        String s = "";
        StringBuilder sb = new StringBuilder();
        long start = System.nanoTime();
        for (int i = 0; i<10000; i++) s+=i + "\n";
        long end = System.nanoTime() - start;
        System.out.println("Конкатенация через +: " + end + " нс");
        start = System.nanoTime();
        for (int i = 0; i<10000; i++) sb.append(i).append("\n");
        String s2 = sb.toString();

        end = System.nanoTime() - start;
        System.out.println("Добавление через StringBuilder.append(): " + end + " нс");
        System.out.println("Результаты совпадают: " + s.equals(s2));


    }
}
