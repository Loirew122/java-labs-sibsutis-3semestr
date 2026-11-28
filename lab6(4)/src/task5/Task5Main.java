package task5;

import java.math.BigDecimal;

public class Task5Main{
    public static void main(String[] args) {
        BigDecimal a = new BigDecimal(0.1);
        BigDecimal b = BigDecimal.valueOf(0.1);
        BigDecimal c = new BigDecimal("0.1");
        double d = 0.1;
        BigDecimal addend = new BigDecimal("0.2");

        System.out.println("BigDecimal: прибавляем точное 0.2");
        System.out.println("new BigDecimal(0.1): " + a.add(addend).toPlainString());
        System.out.println("BigDecimal.valueOf(0.1): " + b.add(addend).toPlainString());
        System.out.println("new BigDecimal(\"0.1\"): " + c.add(addend).toPlainString());
        System.out.println("\ndouble: 0.1 + 0.2 = " + (d + 0.2));
    }
}
