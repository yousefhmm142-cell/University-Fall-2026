package cafe.menu;

import cafe.decorator.Drink;
import cafe.decorator.Food;

/** Builds the catalogue: Menu > Drinks/Food > smaller sections > items. */
public final class CafeMenu {
    private CafeMenu() { }

    public static MenuSection create() {
        MenuSection menu = new MenuSection("Campus Cafe Menu");

        MenuSection drinks = menu.addSubsection("Drinks");
        drinks.addSubsection("Hot Drinks")
                .addItem(new Drink("Espresso", "5.00", "coffee"))
                .addItem(new Drink("Americano", "6.00", "coffee"))
                .addItem(new Drink("Tea", "3.00", "tea"));
        drinks.addSubsection("Cold Drinks")
                .addItem(new Drink("Iced Coffee", "8.00", "coffee"))
                .addItem(new Drink("Lemonade", "6.00", "lemon"));

        MenuSection food = menu.addSubsection("Food");
        food.addSubsection("Sandwiches")
                .addItem(new Food("Falafel Sandwich", "7.00", "bread"))
                .addItem(new Food("Cheese Toast", "9.00", "bread"));
        food.addSubsection("Sweets")
                .addItem(new Food("Chocolate Cake", "10.00", "cake"));
        return menu;
    }
}
