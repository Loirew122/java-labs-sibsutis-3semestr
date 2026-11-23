package task15;

import java.util.List;

public final class Task15Main {
    public static void main(String[] args) {
        PrerequisiteGraph<String> courses = new PrerequisiteGraph<>();
        courses.addCourse("JAVA-201");
        courses.addCourse("JAVA-101");
        courses.addCourse("DB-202");
        courses.addPrerequisite("JAVA-201", "JAVA-101");

        List<String> order = courses.studyOrder();
        System.out.println("Порядок изучения: " + order);
        System.out.println("Повторный расчёт дал тот же порядок: " + order.equals(courses.studyOrder()));

        PrerequisiteGraph<String> cyclic = new PrerequisiteGraph<>();
        cyclic.addCourse("NET-401");
        cyclic.addCourse("A");
        cyclic.addCourse("B");
        cyclic.addCourse("C");
        cyclic.addPrerequisite("NET-401", "A");
        cyclic.addPrerequisite("A", "B");
        cyclic.addPrerequisite("B", "C");
        cyclic.addPrerequisite("C", "A");

        try {
            cyclic.studyOrder();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        try {
            courses.addPrerequisite("JAVA-201", "MISSING-101");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Порядок после отклонения связи: " + courses.studyOrder());
    }
}
