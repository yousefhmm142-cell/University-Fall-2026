package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.decorator.Drink;
import cafe.observer.*;
import cafe.order.Order;
import cafe.order.OrderStatus;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ObserverTest {
    private final KitchenScreen kitchen = new KitchenScreen();
    private final CashierScreen cashier = new CashierScreen();
    private final CustomerApp app = new CustomerApp();
    private final Order order = new Order(7, "Mona");

    @BeforeEach void connect() {
        order.addItem(new Drink("Tea", "3.00", "tea"));
        order.registerObserver(kitchen);
        order.registerObserver(cashier);
        order.registerObserver(app);
    }

    @Test void oneChangeReachesAllThreeScreens() {
        order.moveTo(OrderStatus.PAID);
        assertEquals(List.of("#7 [PAID] Tea"), kitchen.getQueue());
        assertEquals(new BigDecimal("3.00"), cashier.getTakings());
        assertEquals(List.of("Order #7: payment received, total 3.00 ILS"), app.getMessages());
    }

    @Test void kitchenForgetsAnOrderWhenItIsReady() {
        order.moveTo(OrderStatus.PAID);
        order.moveTo(OrderStatus.PREPARING);
        assertEquals(1, kitchen.getQueue().size());
        order.moveTo(OrderStatus.READY);
        assertTrue(kitchen.getQueue().isEmpty());
    }

    @Test void cancelledOrderLeavesTheTakings() {
        order.moveTo(OrderStatus.PAID);
        order.moveTo(OrderStatus.CANCELLED);
        assertEquals(new BigDecimal("0.00"), cashier.getTakings());
        assertEquals(0, cashier.getPaidOrders());
    }

    @Test void removedObserverHearsNothingMore() {
        order.moveTo(OrderStatus.PAID);
        order.removeObserver(app);
        order.moveTo(OrderStatus.PREPARING);
        assertEquals(1, app.getMessages().size());
        assertEquals(List.of("#7 [PREPARING] Tea"), kitchen.getQueue());
    }

    @Test void observerMayRemoveItselfDuringAnUpdate() {
        List<OrderStatus> seen = new ArrayList<>();
        Observer once = new Observer() {
            @Override public void update(OrderUpdate update) {
                seen.add(update.getStatus());
                order.removeObserver(this);
            }
        };
        order.registerObserver(once);
        order.registerObserver(update -> seen.add(null));
        order.moveTo(OrderStatus.PAID);
        order.moveTo(OrderStatus.PREPARING);
        assertEquals(3, seen.size());
        assertEquals(OrderStatus.PAID, seen.get(0));
    }
}
