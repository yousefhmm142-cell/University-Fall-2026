package cafe.observer;

import cafe.order.OrderStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** ConcreteObserver: shows only the orders the kitchen still has to work on. */
public class KitchenScreen implements Observer {
    private final Map<Integer, String> queue = new LinkedHashMap<>();

    @Override public void update(OrderUpdate update) {
        if (update.getStatus() == OrderStatus.PAID || update.getStatus() == OrderStatus.PREPARING) {
            queue.put(update.getOrderNumber(),
                    "#" + update.getOrderNumber() + " [" + update.getStatus() + "] "
                            + String.join(" | ", update.getLines()));
        } else {
            queue.remove(update.getOrderNumber());
        }
    }

    public List<String> getQueue() { return new ArrayList<>(queue.values()); }
}
