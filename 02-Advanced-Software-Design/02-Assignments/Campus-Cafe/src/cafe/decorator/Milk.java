package cafe.decorator;

import java.math.BigDecimal;

/** ConcreteDecorator. */
public class Milk extends ExtraDecorator {
    private static final BigDecimal PRICE = new BigDecimal("1.00");

    public Milk(MenuItem item) { super(item); }

    @Override protected String extraName() { return "Milk"; }

    @Override protected BigDecimal extraCost() { return PRICE; }

    @Override protected String extraIngredient() { return "milk"; }
}
