package task5;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Task5Main{
    // magic отвечает за формат version по каким правилам его читать
    private static final int MAGIC = 0x434F5552; //COUR
    private static final int VERSION = 1;

    private record Course(String code, String title){}

    private static void writeCatalog(Path file, List<Course> courseCatalog) throws IOException{
        try(DataOutputStream outputStream = new DataOutputStream(Files.newOutputStream(file))){
            outputStream.writeInt(MAGIC);
            outputStream.writeInt(VERSION);
            outputStream.writeInt(courseCatalog.size());
            for (Course course : courseCatalog){
                outputStream.writeUTF(course.code);
                outputStream.writeUTF(course.title);

            }
        }
    }
    private static List<Course> readCatalog(Path file) throws IOException{
        List<Course> courses = new ArrayList<>();

        try(DataInputStream input = new DataInputStream(Files.newInputStream(file))){
            int magic = input.readInt();
            if (!Objects.equals(magic, MAGIC)) throw new IOException("Не корректная подпись, " + magic);
            int version = input.readInt();
            if (!Objects.equals(version, VERSION)) throw new IOException("Неизвестная версия: " + version);
            int count = input.readInt();
            if (count<0) throw new IOException("Отрицательное значение");
            for (int i = 0; i<count; i++){
                String code = input.readUTF();
                String title = input.readUTF();
                courses.add(new Course(code, title));
            }
            return courses;

        }
    }
    public static void main(String[] args) throws IOException  {
        List<Course> courseCatalog = List.of(new Course("JAVA-101", "основы java"),
                new Course("DB-202", "основы баз данных"));
        Path file = Files.createTempFile("course5-", ".bin");
        writeCatalog(file, courseCatalog);
        System.out.println("1 - Бинарный файл каталога: " + file.toAbsolutePath());
        List<Course> readCourses = readCatalog(file);
        System.out.println("2 - Прочитанный каталог совпадает с исходным: " + readCourses.equals(courseCatalog));
    }
}
