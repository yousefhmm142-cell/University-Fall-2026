package cafe.decorator;

import java.math.BigDecimal;

/** ConcreteDecorator. */
public class ExtraShot extends ExtraDecorator {
    private static final BigDecimal PRICE = new BigDecimal("2.00");

    public ExtraShot(MenuItem item) { super(item); }

    @Override protected String extraName() { return "Extra Shot"; }

    @Override protected BigDecimal extraCost() { return PRICE; }

    @Override protected String extraIngredient() { return "coffee"; }
}
