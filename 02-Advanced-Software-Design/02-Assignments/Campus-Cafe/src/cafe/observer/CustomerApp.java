package cafe.observer;

import java.util.ArrayList;
import java.util.List;

/** ConcreteObserver: keeps the messages for one customer. */
public class CustomerApp implements Observer {
    private final List<String> messages = new ArrayList<>();

    @Override public void update(OrderUpdate update) {
        messages.add("Order #" + update.getOrderNumber() + ": " + textFor(update));
    }

    private String textFor(OrderUpdate update) {
        switch (update.getStatus()) {
            case PAID:      return "payment received, total " + update.getTotal() + " ILS";
            case PREPARING: return "we are preparing it now";
            case READY:     return "ready, please come and collect it";
            case COLLECTED: return "collected, enjoy!";
            case CANCELLED: return "cancelled, your money was returned";
            default:        return update.getStatus().toString();
        }
    }

    public List<String> getMessages() { return List.copyOf(messages); }
}
