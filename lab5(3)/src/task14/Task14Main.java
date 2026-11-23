package task14;

public final class Task14Main{

    public static void main(String[] args) {
        LruCache<String, String>  cache = new LruCache<>(2);
        cache.put("JAVA-101", "основы java");
        cache.put("DB-202", "основы баз данных");

        System.out.println("Кэш после добавления двух курсов: " + cache);
        String course = cache.get("JAVA-101");
        System.out.println("Прочитали JAVA-101: " + course);
        System.out.println("Порядок после чтения: " + cache);
        cache.put("ALG-301", "основы алгоритмов");
        System.out.println("Кэш после добавления ALG-301: " + cache);
        String course2 = cache.get("DB-202");
        System.out.println("Поиск DB-202 после вытеснения (null — промах): " + course2);




    
    }
}
