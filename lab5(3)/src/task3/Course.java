package task3;

import java.util.Objects;

record Course(CourseId id , String title){
    // Compact constructor сохраняет обязательные инварианты курса.
    Course{
        Objects.requireNonNull(id);
        Objects.requireNonNull(title);
        if (title.isBlank()) throw new IllegalArgumentException("Error");
    }
}
