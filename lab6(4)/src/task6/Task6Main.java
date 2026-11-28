package task6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Task6Main{

    private static List<BigDecimal> allocateDiscount(List<BigDecimal> prices,
        BigDecimal discount, RoundingMode roundingMode){
        BigDecimal totalPrice = BigDecimal.ZERO;
        List<BigDecimal> resultList = new ArrayList<>();

        for (BigDecimal item : prices) totalPrice = totalPrice.add(item);

        for (BigDecimal price : prices){
            // Пропорциональная доля скидки: (скидка * цена) / общая_сумма
            BigDecimal result = discount.multiply(price).divide(totalPrice, 2, roundingMode);
            resultList.add(result);
        }

        BigDecimal allocated = BigDecimal.ZERO;
        for (BigDecimal item : resultList) allocated = allocated.add(item);
        BigDecimal remainder = discount.subtract(allocated);
        // цикл для добавления разницы которая осталась в скидке не добавленная 
        int i = 0;
        while(remainder.signum()!=0){
            if (i > resultList.size() -1) i = 0;
            if (resultList.get(i).signum() == 0) i++;
            if (remainder.signum() > 0) {
                resultList.set(i, resultList.get(i).add(new BigDecimal("0.01")));
                remainder = remainder.subtract(new BigDecimal("0.01"));
            }
            else{
                resultList.set(i, resultList.get(i).subtract(new BigDecimal("0.01")));
                remainder = remainder.add(new BigDecimal("0.01"));
            }
            i++;
        }    
        return resultList;
    }
    public static void main(String[] args) {
        List<BigDecimal> prices = List.of(BigDecimal.ZERO, new BigDecimal("100"),new BigDecimal("100"), new BigDecimal("100") );
        BigDecimal discount =  new BigDecimal("10.00"); // скидка это не коэф а просто 10 число 
        System.out.println("Цены: " + prices);
        System.out.println("Общая скидка: " + discount.toPlainString());
        for (RoundingMode mode : List.of(RoundingMode.HALF_UP, RoundingMode.UP)) {
            List<BigDecimal> shares = allocateDiscount(prices, discount, mode);
            BigDecimal total = BigDecimal.ZERO;
            for (BigDecimal share : shares) {
                total = total.add(share);
            }
            System.out.printf("%s - скидки по позициям: %s; итог: %s%n",
                    mode, shares, total.toPlainString());
        }
    }
}
