package cafe.strategy;

import cafe.decorator.MenuItem;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ConcreteStrategy: for every three drinks the cheapest one is free.
 * It needs the items themselves, which is why the interface receives the list and not the subtotal.
 */
public class DrinkBundleDiscount implements DiscountStrategy {
    private static final int BUNDLE_SIZE = 3;

    @Override public String getName() { return "Drink bundle (every 3rd drink free)"; }

    @Override public BigDecimal discountFor(List<MenuItem> items) {
        List<BigDecimal> drinkPrices = new ArrayList<>();
        for (MenuItem item : items) {
            if (item.isDrink()) {
                drinkPrices.add(item.cost());
            }
        }
        Collections.sort(drinkPrices);

        BigDecimal discount = new BigDecimal("0.00");
        int freeDrinks = drinkPrices.size() / BUNDLE_SIZE;
        for (int i = 0; i < freeDrinks; i++) {
            discount = discount.add(drinkPrices.get(i));
        }
        return discount;
    }
}
