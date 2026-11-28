package task10;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Task10Main{
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.uuuu").
                        withResolverStyle(ResolverStyle.STRICT);
    private static LocalDate parseDate(String fieldName, String value){
        try {
            return LocalDate.parse(value, formatter);
        } catch (DateTimeParseException e) {
            String message = "Поле '" + fieldName + "': некорректная дата '" + value + "'";
            throw new IllegalArgumentException(message, e);
        }
    }
    public static void main(String[] args) {
        String[] values = {"29.02.2024", "29.02.2023"};
        for (String item : values){
            try {
                LocalDate date = parseDate("date1", item);
                System.out.println("correct : " + date);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + ", " + e.getCause());
            }
        }
    }
}
/*
DateTimeFormatter задаёт, как записана дата, а ResolverStyle.STRICT проверяет, существует ли она.
Например, 31.04.2024 подходит по форме, но такой даты нет. Для строгого разбора здесь используем dd.MM.uuuu

*/