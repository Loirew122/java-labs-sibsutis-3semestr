package task7;

import java.util.Arrays;
import java.util.Random;
import java.util.random.RandomGenerator;

public class Task7Main{
    private static double[] generateSample(RandomGenerator generator, int size){
        double[] arr  = new double[size];
        for (int i = 0; i<size; i++) arr[i] = generator.nextDouble(0.0, 100.0);
        return arr;
    }
    public static void main(String[] args) {
        final int size = 10 ;
        double[] arr = generateSample(new Random(), size);
        double max  = Arrays.stream(arr).max().getAsDouble();
        double min  = Arrays.stream(arr).min().getAsDouble();
        System.out.println("Обычная выборка: " + size + " чисел из диапазона [0.0, 100.0)");
        System.out.printf("Минимум: %s; максимум: %s%n", min, max);
        for (int i = 0; i<size; i++){
            System.out.printf("%d - исходное число: %s; округлённое: %d%n",
                    i + 1, arr[i], Math.round(arr[i]));
        }

        double[] first = generateSample(new Random(42L), size);
        double[] second = generateSample(new Random(42L), size);
        double[] third =  generateSample(new Random(), size);
        System.out.println();
        System.out.println("Первый генератор (seed = 42): " + Arrays.toString(first));
        System.out.println("Второй генератор (seed = 42): " + Arrays.toString(second));
        System.out.println("Выборки с seed = 42 совпадают: " + Arrays.equals(first, second));
        System.out.println("Генератор без заданного seed: " + Arrays.toString(third));
        System.out.println("Эта выборка совпадает с выборкой для seed = 42: " + Arrays.equals(first, third));

    }
}
