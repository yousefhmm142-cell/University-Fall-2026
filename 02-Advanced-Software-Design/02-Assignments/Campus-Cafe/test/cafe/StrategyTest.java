package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.decorator.*;
import cafe.order.Order;
import cafe.strategy.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class StrategyTest {
    private static MenuItem drink(String price) { return new Drink("Drink", price, "coffee"); }

    private static BigDecimal money(String value) { return new BigDecimal(value); }

    @Test void newOrderStartsWithNoDiscount() {
        Order order = new Order(1, "Ali");
        order.addItem(drink("8.00"));
        assertEquals(money("8.00"), order.getTotal());
    }

    @Test void strategyCanBeSwappedAtRuntime() {
        Order order = new Order(1, "Ali");
        order.addItem(drink("5.00"));
        order.addItem(drink("6.00"));
        order.addItem(drink("3.00"));
        order.setDiscountStrategy(new StudentDiscount());
        assertEquals(money("11.90"), order.getTotal());
        order.setDiscountStrategy(new DrinkBundleDiscount());
        assertEquals(money("11.00"), order.getTotal());
        order.setDiscountStrategy(new NoDiscount());
        assertEquals(money("14.00"), order.getTotal());
    }

    @Test void studentDiscountIsRoundedToTwoDigits() {
        // 15% of 27.50 is 4.125
        assertEquals(money("4.13"), new StudentDiscount().discountFor(List.of(drink("27.50"))));
    }

    @Test void bundleNeedsThreeDrinks() {
        assertEquals(money("0.00"), new DrinkBundleDiscount().discountFor(List.of(drink("5.00"), drink("6.00"))));
    }

    @Test void bundleIgnoresFood() {
        MenuItem cake = new Food("Cake", "1.00", "cake");
        assertEquals(money("3.00"), new DrinkBundleDiscount()
                .discountFor(List.of(cake, drink("5.00"), drink("3.00"), drink("6.00"))));
    }

    @Test void sixDrinksGiveTwoFree() {
        assertEquals(money("3.00"), new DrinkBundleDiscount().discountFor(List.of(
                drink("4.00"), drink("1.00"), drink("6.00"), drink("2.00"), drink("5.00"), drink("3.00"))));
    }

    /** Shows Open-Closed: a new rule is added here and Order is not touched. */
    @Test void orderAcceptsAStrategyItHasNeverSeen() {
        Order order = new Order(1, "Ali");
        order.addItem(drink("8.00"));
        order.setDiscountStrategy(new DiscountStrategy() {
            @Override public String getName() { return "Opening day"; }
            @Override public BigDecimal discountFor(List<MenuItem> items) { return money("1.00"); }
        });
        assertEquals(money("7.00"), order.getTotal());
    }
}
