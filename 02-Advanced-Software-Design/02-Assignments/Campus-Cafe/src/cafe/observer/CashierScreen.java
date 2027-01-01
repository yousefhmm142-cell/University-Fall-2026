package cafe.observer;

import cafe.order.OrderStatus;
import java.math.BigDecimal;

/** ConcreteObserver: only cares about money coming in and going back out. */
public class CashierScreen implements Observer {
    private BigDecimal takings = new BigDecimal("0.00");
    private int paidOrders;

    @Override public void update(OrderUpdate update) {
        if (update.getStatus() == OrderStatus.PAID) {
            takings = takings.add(update.getTotal());
            paidOrders++;
        } else if (update.getStatus() == OrderStatus.CANCELLED) {
            takings = takings.subtract(update.getTotal());
            paidOrders--;
        }
    }

    public BigDecimal getTakings() { return takings; }

    public int getPaidOrders() { return paidOrders; }
}
