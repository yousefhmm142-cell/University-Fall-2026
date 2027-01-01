package cafe.decorator;

import java.math.BigDecimal;

/** ConcreteDecorator. */
public class Syrup extends ExtraDecorator {
    private static final BigDecimal PRICE = new BigDecimal("1.50");

    public Syrup(MenuItem item) { super(item); }

    @Override protected String extraName() { return "Syrup"; }

    @Override protected BigDecimal extraCost() { return PRICE; }

    @Override protected String extraIngredient() { return "syrup"; }
}
