package task5;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.ListIterator;

public final class Task5Main{
    public static void main(String[] args) {
        List<String> courseCatalog = List.of("JAVA-101", "DB-202", "ALG-301", "JAVA-101");
        List<String> courses = new ArrayList<>(courseCatalog);
        // воспроизведение исключения при удалении 
        try{
            for (String item : courses){
                if (item.equals("DB-202")) courses.remove("ALG-301");
            }
        } catch (ConcurrentModificationException e ) { System.out.println("Error : " + e.getClass().getSimpleName());}
        courses.add(2, "ALG-301");
        System.out.println("Current courses : " + courses.toString() );
        // исправление через итератор 
        ListIterator<String>  it = courses.listIterator();
        boolean flagDeteleALG301 = false;
        while (it.hasNext()) {
            
            String item = it.next(); // Шагнули на "DB-202"
            if ("DB-202".equals(item) && it.hasNext() && !flagDeteleALG301) {
                it.next();// Шагнули вперед на "ALG-301"
                it.remove();   // Удалили "ALG-301"
                it.previous(); // Вернули курсор назад на "DB-202"
                flagDeteleALG301 = true;
            }
        }
        System.out.println("Success removed ALG-301 with iterator : " + courses.toString());
        // исправление через removeIf
        courses.add(2, "ALG-301");
        System.out.println("Вернули ALG-301 чтобы удалить заново : " + courses.toString());
        courses.removeIf(course -> course.equals("ALG-301"));
        System.out.println("Success removed ALG-301 with removeIf : " + courses.toString());

    }
}