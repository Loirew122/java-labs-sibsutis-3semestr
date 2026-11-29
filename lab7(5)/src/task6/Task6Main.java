package task6;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Task6Main{
    private static  void replaceCatalog(Path target, String text) throws IOException{
        Path parent = target.toAbsolutePath().getParent();
        Path temp = Files.createTempFile(parent, "courses-", ".tmp");
        try(BufferedWriter writer = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)){
            writer.write(text);
        }
        try {
            // ATOMIC_MOVE заменяет файл без промежуточного состояния.
            Files.move(temp, target, StandardCopyOption.ATOMIC_MOVE);
        } catch(AtomicMoveNotSupportedException e) {
            System.out.println("Атомарное перемещение недоступно, " + e.getMessage());
            // REPLACE_EXISTING заменяет существующий целевой файл без гарантии атомарности.
            Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
        }

    }
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("course6-");
        Path target = dir.resolve("course.txt");
        Files.writeString(target, "JAVA-101;Основы Java", StandardCharsets.UTF_8);

        String newText = "JAVA-102;Коллекции\nDB-202;Основы баз данных";
        replaceCatalog(target, newText);

        String actual = Files.readString(target, StandardCharsets.UTF_8);
        boolean result = actual.equals(newText);
        if (!result) throw new IllegalStateException("Тексты не совпали");
        System.out.println("Тексты совпали : " + result);
        System.out.println("путь :" + target.toAbsolutePath());
        System.out.println("новая запись внутри :\n" + actual);

    }
}
