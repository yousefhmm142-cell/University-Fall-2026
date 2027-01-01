package cafe.strategy;

import cafe.decorator.MenuItem;
import java.math.BigDecimal;
import java.util.List;

/** ConcreteStrategy. Having it avoids a null check in Order, like FlyNoWay in the duck example. */
public class NoDiscount implements DiscountStrategy {
    @Override public String getName() { return "No discount"; }

    @Override public BigDecimal discountFor(List<MenuItem> items) { return new BigDecimal("0.00"); }
}
