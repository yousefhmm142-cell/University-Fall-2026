package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.decorator.*;
import cafe.menu.CafeMenu;
import cafe.menu.Extra;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class DecoratorTest {
    private final MenuItem espresso = new Drink("Espresso", "5.00", "coffee");

    @Test void plainItemWorksWithoutAnyExtra() {
        assertEquals("Espresso", espresso.getDescription());
        assertEquals(new BigDecimal("5.00"), espresso.cost());
    }

    @Test void threeStackedExtrasAddUpThroughTheChain() {
        MenuItem item = new Syrup(new Milk(new ExtraShot(espresso)));
        assertEquals("Espresso, Extra Shot, Milk, Syrup", item.getDescription());
        assertEquals(new BigDecimal("9.50"), item.cost());
        assertEquals(List.of("coffee", "coffee", "milk", "syrup"), item.getIngredients());
    }

    @Test void sameExtraCanBeAddedTwice() {
        assertEquals(new BigDecimal("9.00"), new ExtraShot(new ExtraShot(espresso)).cost());
    }

    @Test void wrappingDoesNotChangeTheOriginalItem() {
        new Milk(espresso).cost();
        assertEquals(new BigDecimal("5.00"), espresso.cost());
    }

    @Test void wrappedItemKeepsItsKind() {
        assertTrue(new Milk(espresso).isDrink());
        assertFalse(new ExtraCheese(new Food("Toast", "9.00", "bread")).isDrink());
    }

    @Test void menuOffersOnlyExtrasThatFitTheItem() {
        assertEquals(List.of(Extra.EXTRA_SHOT, Extra.MILK, Extra.SYRUP), Extra.availableFor(espresso));
        assertThrows(IllegalArgumentException.class, () -> Extra.EXTRA_CHEESE.addTo(espresso));
    }

    @Test void catalogueIsATreeWithEightItems() {
        assertEquals(2, CafeMenu.create().getSubsections().size());
        assertEquals("Hot Drinks", CafeMenu.create().getSubsections().get(0).getSubsections().get(0).getName());
        assertEquals(8, CafeMenu.create().allItems().size());
    }
}
