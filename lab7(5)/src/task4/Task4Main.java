package task4;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Task4Main{
    static long countLines(Path file) throws IOException {
        try(Stream<String>  lines = Files.lines(file) ){
            return lines.count();
        }
    }
    static Stream<String> returnClosedStream(Path file) throws IOException{
        try(Stream<String>  lines = Files.lines(file) ){
            return lines;
        }
    }
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("courses4-", ".txt");
        Files.writeString(file, new String("\"JAVA-101;Основы Java\"\n\"JAVA-102;Коллекции\""),
                StandardCharsets.UTF_8);
        System.out.println("1 - Строк прочитано: " + countLines(file));
        Stream<String> closedLines = returnClosedStream(file);
        try{
            closedLines.count();
            throw new AssertionError("Закрытый поток неожиданно сработал");
        } catch(IllegalStateException e){
            System.out.println("2 - закрытый поток использовать нельзя, " + e.getMessage());
        }
    }
}
//return из try работает так: вычислить возвращаемое выражение →
//закрыть ресурс → передать результат вызывающему.
//В первом случае возвращается результат чтения, во втором — сам закрытый ресурс.