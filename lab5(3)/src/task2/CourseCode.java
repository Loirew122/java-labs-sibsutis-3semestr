package task2;
import java.util.Objects;
final class CourseCode{
    private final String value;
    CourseCode(String value){
        this.value = Objects.requireNonNull(value);
    }
    @Override
    public boolean equals(Object other){
        if (this == other) return true;
        if (!(other instanceof CourseCode courseCode)) return false;
        return Objects.equals(this.value, courseCode.value);
    }
    @Override
    public int hashCode(){
        return value.hashCode();
    }
    @Override 
    public String toString(){
        return value;
    }
}