package cafe.strategy;

import cafe.decorator.MenuItem;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** ConcreteStrategy: a percentage of everything in the order. */
public class StudentDiscount implements DiscountStrategy {
    private static final BigDecimal RATE = new BigDecimal("0.15");

    @Override public String getName() { return "Student discount (15%)"; }

    @Override public BigDecimal discountFor(List<MenuItem> items) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (MenuItem item : items) {
            subtotal = subtotal.add(item.cost());
        }
        return subtotal.multiply(RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
