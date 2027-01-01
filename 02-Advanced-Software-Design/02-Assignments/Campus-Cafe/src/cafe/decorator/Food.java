package cafe.decorator;

import java.math.BigDecimal;
import java.util.List;

/** ConcreteComponent: a base food item with no extras. */
public class Food implements MenuItem {
    private final String name;
    private final BigDecimal price;
    private final String ingredient;

    public Food(String name, String price, String ingredient) {
        this.name = name;
        this.price = new BigDecimal(price);
        this.ingredient = ingredient;
    }

    @Override public String getDescription() { return name; }

    @Override public BigDecimal cost() { return price; }

    @Override public List<String> getIngredients() { return List.of(ingredient); }

    @Override public boolean isDrink() { return false; }
}
