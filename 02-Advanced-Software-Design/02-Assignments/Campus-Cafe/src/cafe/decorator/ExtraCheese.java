package cafe.decorator;

import java.math.BigDecimal;

/** ConcreteDecorator. */
public class ExtraCheese extends ExtraDecorator {
    private static final BigDecimal PRICE = new BigDecimal("2.00");

    public ExtraCheese(MenuItem item) { super(item); }

    @Override protected String extraName() { return "Extra Cheese"; }

    @Override protected BigDecimal extraCost() { return PRICE; }

    @Override protected String extraIngredient() { return "cheese"; }
}
