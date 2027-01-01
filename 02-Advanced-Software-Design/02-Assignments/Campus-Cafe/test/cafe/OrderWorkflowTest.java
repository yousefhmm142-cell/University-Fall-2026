package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.decorator.Drink;
import cafe.observer.CustomerApp;
import cafe.order.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderWorkflowTest {
    private static Order orderWithTea() {
        Order order = new Order(1, "Ali");
        order.addItem(new Drink("Tea", "3.00", "tea"));
        return order;
    }

    @Test void normalPathGoesFromDraftToCollected() {
        Order order = orderWithTea();
        for (OrderStatus next : List.of(OrderStatus.PAID, OrderStatus.PREPARING, OrderStatus.READY, OrderStatus.COLLECTED)) {
            order.moveTo(next);
            assertEquals(next, order.getStatus());
        }
    }

    @Test void stepsCannotBeSkipped() {
        Order order = orderWithTea();
        assertThrows(IllegalStateException.class, () -> order.moveTo(OrderStatus.READY));
        assertEquals(OrderStatus.DRAFT, order.getStatus());
    }

    @Test void finishedOrdersDoNotMove() {
        for (OrderStatus next : OrderStatus.values()) {
            assertFalse(OrderStatus.COLLECTED.canMoveTo(next));
            assertFalse(OrderStatus.CANCELLED.canMoveTo(next));
        }
    }

    @Test void paidOrderCannotBeEdited() {
        Order order = orderWithTea();
        order.moveTo(OrderStatus.PAID);
        assertThrows(IllegalStateException.class, () -> order.addItem(new Drink("Tea", "3.00", "tea")));
        assertThrows(IllegalStateException.class, () -> order.removeItem(0));
    }

    /** The desk gets a fake number source, which is possible because it depends on the interface. */
    @Test void deskListsOnlyPaidAndUnfinishedOrders() {
        OrderDesk desk = new OrderDesk(() -> 500, List.of());
        Order draft = desk.openOrder("Ali", new CustomerApp());
        Order paid = desk.openOrder("Sara", new CustomerApp());
        paid.moveTo(OrderStatus.PAID);
        assertEquals(500, draft.getNumber());
        assertEquals(List.of(paid), desk.activeOrders());
    }
}
