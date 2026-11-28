package task4;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Task4Main{
    private static int parseInteger(Integer item){
        Objects.requireNonNull(item, "Ожидался Integer, получен null");
        return item.intValue();
    }
    public static void main(String[] args) {
        // Перехватываем NullPointerException, чтобы продолжить демонстрацию.
        Integer error = null;
        try {
            int a = error;
        } catch (NullPointerException e) {
            System.out.println("Распаковка null без проверки: NullPointerException");
        }

        Integer b = 127; Integer b2 = 127;
        Integer c = 128; Integer c2 = 128;
        System.out.println("Два Integer со значением 127: == " + (b == b2) + ", equals: " + b.equals(b2));
        System.out.println("Два Integer со значением 128: == " + (c == c2) + ", equals: " + c.equals(c2));

        // Arrays.asList() допускает null, в отличие от List.of().
        List<Integer> nums = Arrays.asList(null, 0, 5);
        for (Integer item : nums){
            try{
                int d = parseInteger(item);
                System.out.printf("Вход %s - результат распаковки: %d%n", item, d);
            } catch (NullPointerException e ){
                System.out.printf("Вход %s - отклонён: %s%n", item, e.getMessage());
            }
        }
    }
}
