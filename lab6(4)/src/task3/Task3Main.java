package task3;

import java.util.Iterator;
import java.util.List;

public class Task3Main{
    public static void main(String[] args) {
        List<String> tests = List.of(
            "JAVA-101", "CS-007", "MATH-999",               // валидные (3 шт.)
            "java-101", "JАVA-101", "JAVA-10",              // невалидные: регистр, кириллица 'А', длина (3 шт.)
            "   JAVA-101   ", "JAVA-101    ", "курс JAVA-101"       // невалидные: пробелы и лишний текст (3 шт.)
        );
        Iterator<String> iterator = tests.iterator();
        while(iterator.hasNext()){
            String code = iterator.next();
            System.out.printf("\"%s\" - %s%n", code,
             code.matches("[A-Z]+-[0-9]{3}") ? "допустимый код" : "недопустимый код");
        }
    }   
}
