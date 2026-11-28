package task1;
public class Task1Main{
    public static void main(String[] args) {
        String a = "JAVA-101";
        String e = "JAVA-101";
        String b = new String("JAVA-101");
        String c = "JAVA-" + "101" ;
        String prefix = "JAVA-";
        String d = prefix + "101";
        String f = a.intern();

        System.out.println("Два литерала: == " + (a == e) + ", equals: " + a.equals(e));
        System.out.println("Литерал и new String: == " + (a == b) + ", equals: " + a.equals(b));
        System.out.println("Конкатенация при компиляции: == " + (a == c) + ", equals: " + a.equals(c));
        System.out.println("Конкатенация при выполнении: == " + (a == d) + ", equals: " + a.equals(d));
        System.out.println("Строка из конкатенации и результат intern(): == "
                + (d == f) + ", equals: " + d.equals(f));

    }
}
