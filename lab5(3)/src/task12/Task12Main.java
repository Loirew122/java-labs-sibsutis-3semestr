package task12;
public class Task12Main{
    private record Course(String id, String title){}
    public static void main(String[] args){
        Repository<String, Course> repo = new InMemoryRepository<>(course -> course.id());
        repo.save(new Course("JAVA-101", "основы java"));
        repo.save(new Course("DB-202", "основы баз данных"));
        System.out.println("Поиск курса JAVA-101: " + repo.findById("JAVA-101"));
        System.out.println("Поиск отсутствующего курса JAVA-777: " + repo.findById("JAVA-777"));

        repo.save(new Course("JAVA-101", "продвинутая java"));
        System.out.println("Курс JAVA-101 после повторного сохранения: " + repo.findById("JAVA-101"));
        System.out.println("Все курсы до удаления: " + repo.findAll());
        System.out.println("Курс DB-202 удалён: " + repo.deleteById("DB-202"));
        System.out.println("Все курсы после удаления: " + repo.findAll());
        

    }
}
