package task13;
import java.util.Locale;
public class Task13Main{
    private static String normalizeTitle(String title){
        String stripped = title.strip();
        String collapsed = stripped.replaceAll("\\p{javaWhitespace}+", " ");
        return collapsed.toLowerCase(Locale.ROOT);
    }
    public static void main(String[] args) {
        String firstTitle = "  java BASIcs";
        String secondTitle = "JAVA BASICS";
        String firstKey = normalizeTitle(firstTitle);
        String secondKey = normalizeTitle(secondTitle);
        System.out.printf("'%s' - '%s'%n'%s' - '%s'%n", firstTitle, firstKey, secondTitle, secondKey);
    }
}