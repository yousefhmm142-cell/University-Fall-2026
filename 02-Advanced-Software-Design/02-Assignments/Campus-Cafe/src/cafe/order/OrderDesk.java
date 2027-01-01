package cafe.order;

import cafe.observer.Observer;
import cafe.singleton.OrderNumberSource;
import java.util.ArrayList;
import java.util.List;

/** Opens orders, connects the shop screens to them, and remembers them. */
public class OrderDesk {
    private final OrderNumberSource numbers;
    private final List<Observer> shopScreens;
    private final List<Order> orders = new ArrayList<>();

    public OrderDesk(OrderNumberSource numbers, List<Observer> shopScreens) {
        this.numbers = numbers;
        this.shopScreens = List.copyOf(shopScreens);
    }

    public Order openOrder(String customerName, Observer customerApp) {
        Order order = new Order(numbers.nextNumber(), customerName);
        for (Observer screen : shopScreens) {
            order.registerObserver(screen);
        }
        order.registerObserver(customerApp);
        orders.add(order);
        return order;
    }

    /** Paid orders that still need something from the staff. */
    public List<Order> activeOrders() {
        List<Order> active = new ArrayList<>();
        for (Order order : orders) {
            if (order.getStatus() != OrderStatus.DRAFT && !order.getStatus().isFinished()) {
                active.add(order);
            }
        }
        return active;
    }
}
