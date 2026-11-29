package task8;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Task8Main{
    private record LineError(long lineNumber, String message){}

    private record ImportStats(long processed, long valid, long invalid,
                               List<LineError> errors, boolean stoppedEarly){}

    private static ImportStats importFile(Path file, int maxSavedErrors, long stopAfterError)
    throws IOException {
        String line;
        List<LineError> errors = new ArrayList<>();
        boolean stoppedEarlyer = false;
        long processed = 0L, valid = 0L, invalid = 0L;
        if(maxSavedErrors <0 || stopAfterError <=0) throw new IllegalArgumentException("error");
        try(BufferedReader reader = Files.newBufferedReader(file)){
            while((line = reader.readLine()) !=null){
                processed++;
                String[] newLine = line.split(";", -1);
                if (newLine.length !=2 || newLine[0].isBlank() || newLine[1].isBlank()) {
                    invalid++;
                    if (errors.size() < maxSavedErrors)
                        errors.add(new LineError(processed, "error"));
                }
                else valid++;
                if (stopAfterError == invalid){
                    stoppedEarlyer = true;
                    break;
                }
            }
        }
        return new ImportStats(processed, valid, invalid, errors, stoppedEarlyer);
    }

    public static void main(String[] args) throws IOException {
        Path smallFile = Files.createTempFile("course8-small-", ".txt");
        String[] catalog = {"JAVA-101;Основы Java", "BROKEN", "JAVA-102;Коллекции",
                "DB-202;", "DB-303;Основы баз данных"};
        Files.writeString(smallFile, String.join("\n", catalog), StandardCharsets.UTF_8);

        ImportStats limited = importFile(smallFile, 1, 2);
        System.out.println("LIMITED : processed : " + limited.processed() + ", valid : " + limited.valid() +
                ", invalid : " + limited.invalid() + "\nerrors : " + limited.errors() +
                ", stoppedEarly : " + limited.stoppedEarly);
        ImportStats full = importFile(smallFile, 1, 3);
        System.out.println("FULL : processed : " + full.processed() + ", valid : " + full.valid() +
                ", invalid : " + full.invalid() + "\nerrors : " + full.errors() +
                ", stoppedEarly : " + full.stoppedEarly);

        Path largeFile = Files.createTempFile("course8-large-", ".txt");
        String course = "JAVA-101;Основы Java";
        int iteration = 4_000_000;
        try(BufferedWriter writer = Files.newBufferedWriter(largeFile)){
            for (int i = 0; i<iteration; i++){
                writer.write(course);
                writer.newLine();
            }
        }
        System.out.println("size : " + Files.size(largeFile) + "bait");
        ImportStats largeStats = importFile(largeFile, 0, 1);
        System.out.println("LARGESTATS : processed : " + largeStats.processed() + ", valid : " + largeStats.valid() +
                ", invalid : " + largeStats.invalid() + "\nerrors : " + largeStats.errors() +
                ", stoppedEarly : " + largeStats.stoppedEarly);



    }
}
