package task3;

import java.util.Objects;

record CourseId(String value){
    // Compact constructor не допускает некорректный и нестабильный ключ Map.
    CourseId{
        Objects.requireNonNull(value);
        if (value.isBlank()) throw new IllegalArgumentException("Error");
    }
}
