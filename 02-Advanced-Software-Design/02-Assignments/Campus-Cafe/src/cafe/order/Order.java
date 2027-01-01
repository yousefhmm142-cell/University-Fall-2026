package cafe.order;

import cafe.decorator.MenuItem;
import cafe.observer.Observer;
import cafe.observer.OrderUpdate;
import cafe.observer.Subject;
import cafe.strategy.DiscountStrategy;
import cafe.strategy.NoDiscount;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** ConcreteSubject for the screens, and Context for the discount strategy. */
public class Order implements Subject {
    private final int number;
    private final String customerName;
    private final List<MenuItem> items = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();
    private DiscountStrategy discountStrategy = new NoDiscount();
    private OrderStatus status = OrderStatus.DRAFT;

    public Order(int number, String customerName) {
        this.number = number;
        this.customerName = customerName;
    }

    public void addItem(MenuItem item) {
        requireDraft();
        items.add(item);
    }

    public void removeItem(int index) {
        requireDraft();
        items.remove(index);
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        requireDraft();
        this.discountStrategy = discountStrategy;
    }

    /** After payment the price is agreed, so the content must not change any more. */
    private void requireDraft() {
        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException("Order #" + number + " is already " + status);
        }
    }

    public BigDecimal getSubtotal() {
        BigDecimal subtotal = new BigDecimal("0.00");
        for (MenuItem item : items) {
            subtotal = subtotal.add(item.cost());
        }
        return subtotal;
    }

    public BigDecimal getDiscount() { return discountStrategy.discountFor(getItems()); }

    public BigDecimal getTotal() { return getSubtotal().subtract(getDiscount()); }

    public void moveTo(OrderStatus next) {
        if (!status.canMoveTo(next)) {
            throw new IllegalStateException("Order #" + number + " cannot go from " + status + " to " + next);
        }
        status = next;
        notifyObservers();
    }

    @Override public void registerObserver(Observer observer) { observers.add(observer); }

    @Override public void removeObserver(Observer observer) { observers.remove(observer); }

    @Override public void notifyObservers() {
        OrderUpdate update = new OrderUpdate(number, customerName, status, describeItems(), getTotal());
        // Loop over a copy: an observer may remove itself while it is being notified.
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(update);
        }
    }

    private List<String> describeItems() {
        List<String> lines = new ArrayList<>();
        for (MenuItem item : items) {
            lines.add(item.getDescription());
        }
        return lines;
    }

    /** Everything this order uses from stock. Callers do not have to walk through the items. */
    public List<String> getIngredients() {
        List<String> all = new ArrayList<>();
        for (MenuItem item : items) {
            all.addAll(item.getIngredients());
        }
        return all;
    }

    public boolean isEmpty() { return items.isEmpty(); }

    public int getNumber() { return number; }

    public String getCustomerName() { return customerName; }

    public List<MenuItem> getItems() { return List.copyOf(items); }

    public String getDiscountName() { return discountStrategy.getName(); }

    public OrderStatus getStatus() { return status; }
}
