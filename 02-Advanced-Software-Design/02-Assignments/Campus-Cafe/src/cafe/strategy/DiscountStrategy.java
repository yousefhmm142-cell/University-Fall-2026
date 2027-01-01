package cafe.strategy;

import cafe.decorator.MenuItem;
import java.math.BigDecimal;
import java.util.List;

/** Strategy: one interchangeable way of calculating a discount. */
public interface DiscountStrategy {
    String getName();

    /** Amount to take off the subtotal. */
    BigDecimal discountFor(List<MenuItem> items);
}
