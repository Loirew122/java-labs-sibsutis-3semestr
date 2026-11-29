package task9;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;

public class Task9Main{
    private static final int MAGIC = 0x434F5552;
    private static final int VERSION_1 = 1;
    private static final int VERSION_2 = 2;

    private record Course(String code, String title, boolean archived){}

    private static void writeV1(Path file, List<Course> courses) throws IOException {
        try(DataOutputStream output = new DataOutputStream(Files.newOutputStream(file))){
            output.writeInt(MAGIC);
            output.writeInt(VERSION_1);
            output.writeInt(courses.size());
            for(Course course : courses){
                output.writeUTF(course.code());
                output.writeUTF(course.title());
            }
        }
    }
    private static List<Course> readCatalog(Path file) throws IOException {
        byte[] bytes = Files.readAllBytes(file);
        try (DataInputStream input = new DataInputStream(new ByteArrayInputStream(bytes))) {
            int magic = input.readInt();
            if (magic != MAGIC) throw new IOException("Некорректная подпись: " + magic);
            int version = input.readInt();
            return switch (version) {
                case VERSION_1 -> readV1(input);
                case VERSION_2 -> readV2(bytes);
                default -> throw new IOException("Неизвестная версия: " + version);
            };
        }
    }
    private static List<Course> readV1 (DataInputStream input)throws IOException {
        List<Course> courses = new ArrayList<>();

        int count = input.readInt();
        if (count<0) throw new IOException("Отрицательное значение");
        for (int i = 0; i<count; i++){
            String code = input.readUTF();
            String title = input.readUTF();
            courses.add(new Course(code, title, false));
        }
        if (input.read() !=-1) throw new IOException("есть лишние байты");
        

        return courses;
    }
    private static void writeV2(Path file, List<Course> courses) throws IOException{
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try(DataOutputStream output = new DataOutputStream(buffer)){
            output.writeInt(MAGIC);
            output.writeInt(VERSION_2);
            output.writeInt(courses.size());
            for(Course course : courses){
                output.writeUTF(course.code());
                output.writeUTF(course.title());
                output.writeBoolean(course.archived());
            }
        }
        byte[] payload = buffer.toByteArray();
        CRC32 checksum = new CRC32();
        checksum.update(payload);
        long checksumValue = checksum.getValue();
        try(DataOutputStream output = new DataOutputStream(Files.newOutputStream(file))) {
            output.write(payload);
            output.writeLong(checksumValue);
        }
    }
    private static List<Course> readV2(byte[] bytes) throws IOException {
        if (bytes.length < 3 * Integer.BYTES + Long.BYTES) {
            throw new IOException("Файл v2 слишком короткий для заголовка и контрольной суммы");
        }

        // Последние байты содержат сохранённую CRC и не входят в расчёт.
        int payloadLength = bytes.length - Long.BYTES;
        long storedChecksum = ByteBuffer.wrap(bytes, payloadLength, Long.BYTES).getLong();
        CRC32 checksum = new CRC32();
        checksum.update(bytes, 0, payloadLength);
        if (checksum.getValue() != storedChecksum) {
            throw new IOException("Контрольная сумма не совпала");
        }

        // Подпись и версию уже проверили; ограничиваем чтение областью до CRC.
        int headerPrefix = 2 * Integer.BYTES;
        try (DataInputStream input = new DataInputStream(
                new ByteArrayInputStream(bytes, headerPrefix, payloadLength - headerPrefix))) {
            int count = input.readInt();
            if (count < 0) throw new IOException("Отрицательное количество курсов");

            List<Course> courses = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                String code = input.readUTF();
                String title = input.readUTF();
                boolean archived = input.readBoolean();
                courses.add(new Course(code, title, archived));
            }
            if (input.read() != -1) throw new IOException("Лишние байты перед контрольной суммой");
            return courses;
        }
    }

    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("courses9-v1-", ".bin");
        List<Course> original = List.of(
                new Course("JAVA-101", "Основы Java", false),
                new Course("DB-202", "Основы баз данных", false));
        writeV1(file, original);

        List<Course> migrated = readCatalog(file);
        if (!original.equals(migrated)) {
            throw new IllegalStateException("Мигрированный каталог не совпадает с ожидаемым");
        }

        System.out.println("1 - Файл v1: " + file.toAbsolutePath());
        System.out.println("Каталог после миграции: " + migrated);

        Path v2File = Files.createTempFile("courses9-v2-", ".bin");
        List<Course> current = List.of(
                new Course("JAVA-101", "Основы Java", false),
                new Course("DB-202", "Основы баз данных", true));
        writeV2(v2File, current);
        List<Course> restored = readCatalog(v2File);
        if (!current.equals(restored)) {
            throw new IllegalStateException("Прочитанный каталог v2 не совпадает с исходным");
        }

        System.out.println("2 - Файл v2: " + v2File.toAbsolutePath());
        System.out.println("Контрольная сумма совпала, каталог v2 прочитан:");
        for (Course course : restored) {
            System.out.println(course.code() + " — " + course.title() + ", archived=" + course.archived());
        }
    }
}
