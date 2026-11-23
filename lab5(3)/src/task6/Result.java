package task6;

import java.util.Objects;

final class Result<T>{
    private final T value;
    private final String errorMessage;
    private Result(T value, String errorMessage){
        this.value = value;
        this.errorMessage = errorMessage;
    }
    public static <T> Result<T> success(T value){
        Objects.requireNonNull(value);
        return new Result<T>(value, null);

    }
    public static <T> Result<T> failure(String message){
        Objects.requireNonNull(message);
        if (message.isBlank()) throw new IllegalArgumentException();
        return new Result<>(null, message);
    }
    public boolean isSuccess(){
        if (value!=null) return true;
        return false;
    }
    public String errorMessage(){ return errorMessage;}
    public T value(){ return value;}
}