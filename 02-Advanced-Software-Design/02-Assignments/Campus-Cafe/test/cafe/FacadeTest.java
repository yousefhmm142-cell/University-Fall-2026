package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.decorator.*;
import cafe.facade.*;
import cafe.order.Order;
import cafe.order.OrderStatus;
import cafe.payment.*;
import cafe.vendor.QuickPayGateway;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacadeTest {
    private final Inventory inventory = new Inventory();
    private final CheckoutFacade checkout = new CheckoutFacade(inventory, new ReceiptPrinter());
    private final Order order = new Order(42, "Lina");
    private final PaymentProcessor cash = new CashPayment(new BigDecimal("100"));

    @BeforeEach void setUp() {
        inventory.add("coffee", 2);
        inventory.add("milk", 1);
        order.addItem(new Milk(new ExtraShot(new Drink("Espresso", "5.00", "coffee"))));
    }

    @Test void successfulCheckoutTakesStockAndMarksTheOrderPaid() {
        CheckoutResult result = checkout.checkout(order, cash);
        assertTrue(result.isSuccessful());
        assertEquals(OrderStatus.PAID, order.getStatus());
        assertEquals(0, inventory.available("coffee"));
        assertTrue(result.getReceipt().contains("Order #42"));
        assertTrue(result.getReceipt().contains("8.00"));
    }

    @Test void emptyOrderIsRefused() {
        assertFalse(checkout.checkout(new Order(1, "Ali"), cash).isSuccessful());
    }

    @Test void missingStockStopsBeforeThePayment() {
        order.addItem(new Drink("Espresso", "5.00", "coffee"));
        PaymentProcessor mustNotBeUsed = new PaymentProcessor() {
            @Override public String getName() { return "none"; }
            @Override public PaymentResult pay(BigDecimal amount) { throw new AssertionError("paid without stock"); }
            @Override public boolean refund(String reference) { return false; }
        };
        assertEquals("sorry, not enough coffee left", checkout.checkout(order, mustNotBeUsed).getMessage());
        assertEquals(2, inventory.available("coffee"));
        assertEquals(1, inventory.available("milk"));
    }

    @Test void declinedCardPutsTheStockBack() {
        PaymentProcessor badCard = new QuickPayAdapter(new QuickPayGateway(), "1234123412340000");
        assertFalse(checkout.checkout(order, badCard).isSuccessful());
        assertEquals(OrderStatus.DRAFT, order.getStatus());
        assertEquals(2, inventory.available("coffee"));
    }

    @Test void orderCannotBePaidTwice() {
        checkout.checkout(order, cash);
        assertFalse(checkout.checkout(order, cash).isSuccessful());
    }

    @Test void cancellingRefundsAndRestocks() {
        checkout.checkout(order, new QuickPayAdapter(new QuickPayGateway(), "4111111111111111"));
        assertTrue(checkout.cancel(order).isSuccessful());
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
        assertEquals(2, inventory.available("coffee"));
    }

    @Test void orderInPreparationCannotBeCancelled() {
        checkout.checkout(order, cash);
        order.moveTo(OrderStatus.PREPARING);
        assertFalse(checkout.cancel(order).isSuccessful());
        assertEquals(OrderStatus.PREPARING, order.getStatus());
    }
}
