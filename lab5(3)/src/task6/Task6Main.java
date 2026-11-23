package task6;
public final class Task6Main{

    public static void main(String[] args) {
        Result<Integer> resultInt = Result.success(12);
        Result<String> resultStr = Result.success("JAVA-101");
        System.out.println("Успешно созданы resultInt со значением : " + resultInt.value() + 
        ", и resultStr со значением : " + resultStr.value() + ". Оба успешны 1 : " + resultInt.isSuccess()
        + " 2 : " + resultStr.isSuccess());
        Result<Object> resultErr = Result.failure("Курс NET-401 не найден");
        System.out.println("Создан Result с ошибкой : " + resultErr.errorMessage() + 
        ". Успешен : " + resultErr.isSuccess());
        // Компилятор не позволяет присвоить Result<Integer> переменной типа Result<Long>.
        // Result<Long> wrong = resultInt;
        //Task6Main.java:14: error: incompatible types: Result<Integer> cannot be converted to Result<Long>
    }
}
