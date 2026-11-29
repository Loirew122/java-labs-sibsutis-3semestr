package task7;

import com.sun.net.httpserver.Authenticator;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Task7Main{
    private record Course(String code, String title){}
    private record LineError(int lineNumber, String message){}

    private sealed interface ImportResult permits ImportFailure, ImportSuccess{}

    private record ImportSuccess(List<Course> courses) implements ImportResult{}

    private record ImportFailure(List<LineError> errors) implements ImportResult{}

    private static ImportResult importCatalog(Path file) throws IOException {
        List<Course> courses = new ArrayList<>();
        List<LineError> errors = new ArrayList<>();
        try(BufferedReader reader = Files.newBufferedReader(file)){
            long lineNumber = 0;
            String line;
            while((line = reader.readLine()) !=null){
                lineNumber++;
                String[] newLine = line.split(";", -1);
                if (newLine.length !=2 || newLine[0].isBlank() || newLine[1].isBlank())
                    errors.add(new LineError((int)lineNumber, "error"));
                else courses.add(new Course(newLine[0], newLine[1]));
            }
        }
        if (!errors.isEmpty()) return new ImportFailure(errors);
        return new ImportSuccess(courses);
    }
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("courses7");
        Path brokenFile = dir.resolve("broken.txt");
        Path validFile = dir.resolve("valid.txt");
        String[] catalog = {"JAVA-102;Коллекции", "BROKEN",
                "DB-202;Основы баз данных", "DB-303;"};
        Files.writeString(brokenFile, String.join("\n", catalog), StandardCharsets.UTF_8);
        Files.writeString(validFile, catalog[0]+"\n"+catalog[2], StandardCharsets.UTF_8);

        List<Course> oldCatalog = List.of(new Course("JAVA-101", "основы java"));
        List<Course> curCatalog = oldCatalog;

        ImportResult brokenResult = importCatalog(brokenFile);
        if (brokenResult instanceof ImportFailure failure)
            for (LineError error : failure.errors())
                System.out.println("Строка " + error.lineNumber() + ": " + error.message());

        else throw new IllegalStateException("Поврежденный файл неожиданно принят");

        ImportResult validResult = importCatalog(validFile);
        if (validResult instanceof ImportSuccess success)
            curCatalog = success.courses();
        else throw new IllegalStateException("Корректный файл неожиданно отклонён");
        System.out.println("valid :"  + curCatalog);


    }
}


































