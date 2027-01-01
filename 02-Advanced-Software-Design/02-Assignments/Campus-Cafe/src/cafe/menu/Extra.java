package cafe.menu;

import cafe.decorator.ExtraCheese;
import cafe.decorator.ExtraShot;
import cafe.decorator.MenuItem;
import cafe.decorator.Milk;
import cafe.decorator.Syrup;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

/**
 * The extras offered on the menu. Keeping the list here means the screen never
 * names a concrete decorator, so a new extra does not change the user interface.
 */
public enum Extra {
    EXTRA_SHOT("Extra Shot (+2.00)", true, ExtraShot::new),
    MILK("Milk (+1.00)", true, Milk::new),
    SYRUP("Syrup (+1.50)", true, Syrup::new),
    EXTRA_CHEESE("Extra Cheese (+2.00)", false, ExtraCheese::new);

    private final String label;
    private final boolean forDrinks;
    private final UnaryOperator<MenuItem> wrapper;

    Extra(String label, boolean forDrinks, UnaryOperator<MenuItem> wrapper) {
        this.label = label;
        this.forDrinks = forDrinks;
        this.wrapper = wrapper;
    }

    public String getLabel() { return label; }

    public MenuItem addTo(MenuItem item) {
        if (item.isDrink() != forDrinks) {
            throw new IllegalArgumentException(label + " cannot be added to " + item.getDescription());
        }
        return wrapper.apply(item);
    }

    public static List<Extra> availableFor(MenuItem item) {
        List<Extra> result = new ArrayList<>();
        for (Extra extra : values()) {
            if (extra.forDrinks == item.isDrink()) {
                result.add(extra);
            }
        }
        return result;
    }
}
