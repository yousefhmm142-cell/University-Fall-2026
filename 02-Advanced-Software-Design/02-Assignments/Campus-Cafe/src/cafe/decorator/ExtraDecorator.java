package cafe.decorator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Decorator: is a MenuItem (so it can replace one) and has a MenuItem (so it can wrap one).
 * The reference is typed to the interface, otherwise an extra could not wrap another extra.
 */
public abstract class ExtraDecorator implements MenuItem {
    private final MenuItem item;

    protected ExtraDecorator(MenuItem item) {
        this.item = item;
    }

    protected abstract String extraName();

    protected abstract BigDecimal extraCost();

    protected abstract String extraIngredient();

    @Override public String getDescription() { return item.getDescription() + ", " + extraName(); }

    @Override public BigDecimal cost() { return item.cost().add(extraCost()); }

    @Override public List<String> getIngredients() {
        List<String> all = new ArrayList<>(item.getIngredients());
        all.add(extraIngredient());
        return all;
    }

    @Override public boolean isDrink() { return item.isDrink(); }
}
