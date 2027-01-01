package cafe.decorator;

import java.math.BigDecimal;
import java.util.List;

/** Component: the type shared by plain items and wrapped items. */
public interface MenuItem {
    String getDescription();

    BigDecimal cost();

    /** Stock the item uses up. It travels through the wrappers just like the cost does. */
    List<String> getIngredients();

    boolean isDrink();
}
