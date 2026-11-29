package task2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Task2Main{
    public static void main(String[] args) throws IOException {
        String[] catalog = {"JAVA-101;Основы Java",  "JAVA-102;Коллекции"};
        Path dir = Files.createTempDirectory("courses2-");
        Path file = dir.resolve("courses.txt");

        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)){
            for (String item : catalog){
                writer.write(item);
                writer.newLine();
            }
        }

        long lineCount = 0, charCount = 0;
        String line;
        try(BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)){
            while((line = reader.readLine()) !=null){
                lineCount++;
                charCount+=line.length();
            }
        }

        System.out.println("Файл каталога: " + file.toAbsolutePath());
        System.out.println("Строк: " + lineCount);
        System.out.println("Символов без переводов строк: " + charCount);
    }
}
