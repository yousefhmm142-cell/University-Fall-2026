package cafe.facade;

import cafe.order.Order;
import cafe.order.OrderStatus;
import cafe.payment.PaymentProcessor;
import cafe.payment.PaymentResult;
import java.util.HashMap;
import java.util.Map;

/**
 * Facade: one call for checkout and one for cancelling.
 * The order of the steps matters (stock before money), so it is written once, here.
 */
public class CheckoutFacade {
    private final Inventory inventory;
    private final ReceiptPrinter receiptPrinter;
    private final Map<Integer, Payment> payments = new HashMap<>();

    public CheckoutFacade(Inventory inventory, ReceiptPrinter receiptPrinter) {
        this.inventory = inventory;
        this.receiptPrinter = receiptPrinter;
    }

    public CheckoutResult checkout(Order order, PaymentProcessor processor) {
        if (order.getStatus() != OrderStatus.DRAFT) {
            return CheckoutResult.failure("order #" + order.getNumber() + " was already checked out");
        }
        if (order.isEmpty()) {
            return CheckoutResult.failure("the order is empty");
        }
        String missing = inventory.reserve(order.getIngredients());
        if (missing != null) {
            return CheckoutResult.failure("sorry, not enough " + missing + " left");
        }
        PaymentResult result = processor.pay(order.getTotal());
        if (!result.isApproved()) {
            // Nobody paid, so the reserved stock goes back on the shelf.
            inventory.release(order.getIngredients());
            return CheckoutResult.failure("payment failed: " + result.getMessage());
        }
        payments.put(order.getNumber(), new Payment(processor, result.getReference()));
        String receipt = receiptPrinter.print(order, processor.getName(), result.getReference());
        order.moveTo(OrderStatus.PAID);
        return CheckoutResult.success(result.getMessage(), receipt);
    }

    public CheckoutResult cancel(Order order) {
        if (!order.getStatus().canMoveTo(OrderStatus.CANCELLED)) {
            return CheckoutResult.failure("an order that is " + order.getStatus() + " cannot be cancelled");
        }
        if (!payments.get(order.getNumber()).refund()) {
            return CheckoutResult.failure("the refund was refused, the order stays open");
        }
        payments.remove(order.getNumber());
        inventory.release(order.getIngredients());
        order.moveTo(OrderStatus.CANCELLED);
        return CheckoutResult.success("order cancelled and money returned", "");
    }

    /** Remembers how an order was paid, so the refund goes back the same way. */
    private static final class Payment {
        private final PaymentProcessor processor;
        private final String reference;

        Payment(PaymentProcessor processor, String reference) {
            this.processor = processor;
            this.reference = reference;
        }

        boolean refund() { return processor.refund(reference); }
    }
}
