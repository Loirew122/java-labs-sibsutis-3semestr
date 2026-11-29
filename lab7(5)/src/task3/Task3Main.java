package task3;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task3Main{
    public static void main(String[] args) throws IOException {
        String[] catalog = {"JAVA-101;Основы Java", "BROKEN",  "JAVA-102;Коллекции"};
        List<String>  closeOrder = new ArrayList<>();
        StringReader input = new StringReader(String.join("\n", catalog));
        StringWriter output = new StringWriter();

        try(TrakingReader reader = new TrakingReader(input, closeOrder);
            TrakingWriter writer = new TrakingWriter(output, closeOrder)){
            String line;
            while((line = reader.readLine()) != null){
                if (line.equals("BROKEN"))
                    throw new IllegalArgumentException("Некорректная строка : " + line);
                writer.write(line);
                writer.newLine();

                }
        } catch(IllegalArgumentException e){System.out.println(e.getMessage());}


        if (!closeOrder.equals(List.of("writer", "reader"))) {
            throw new IllegalStateException("Неверный порядок закрытия: " + closeOrder);
        }

        String actual = output.toString();
        String expected = catalog[0] + System.lineSeparator();
        if (!actual.equals(expected)) {
            throw new IllegalStateException("В результате должна остаться только первая строка");
        }

        System.out.println("Порядок закрытия: " + closeOrder);
        System.out.println("Частичный результат:");
        System.out.print(actual);
    }
}
