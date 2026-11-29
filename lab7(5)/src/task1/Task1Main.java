package task1;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;


public class Task1Main{
    public static void main(String[] args) throws IOException {
        String[] catalog = {"JAVA-101;Основы Java",  "JAVA-102;Коллекции"};
        // создает директорию на диске
        Path directory = Files.createTempDirectory("courses-");
        // строит путь к файлу
        Path file = directory.resolve("courses.txt");

        String text = String.join("\n", catalog);
        Files.writeString(file, text, StandardCharsets.UTF_8);
        String actual = Files.readString(file, StandardCharsets.UTF_8);
        System.out.println("1 - Файл каталога: " + file.toAbsolutePath());
        if (!actual.equals(text)) {
            throw new IllegalStateException("Прочитанный каталог отличается от записанного");
        }
        System.out.println("Каталог прочитан в UTF-8, текст совпал:");
        System.out.println(actual);

        Path missingFile = directory.resolve("missing.txt");
        try{
            Files.readString(missingFile, StandardCharsets.UTF_8);
            throw new IllegalStateException("Чтение отсутствующего файла неожиданно удалось");
        } catch(NoSuchFileException e) {
            System.out.println("2 - Файл отсутствует: " + missingFile);
        }

        try{
            Files.readString(directory, StandardCharsets.UTF_8);
            throw new IllegalStateException("Чтение директории как файла неожиданно удалось");

        } catch(IOException e){
            System.out.println("3 - Не удалось прочитать директорию как файл: " + directory);
            System.out.println("Причина: " + e.getMessage());
        }
    }
}
