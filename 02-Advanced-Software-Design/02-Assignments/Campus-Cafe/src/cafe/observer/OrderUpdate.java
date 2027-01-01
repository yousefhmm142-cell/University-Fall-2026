package cafe.observer;

import cafe.order.OrderStatus;
import java.math.BigDecimal;
import java.util.List;

/**
 * The data pushed to observers. It is a read-only copy, so a screen
 * can show an order but can never change it.
 */
public class OrderUpdate {
    private final int orderNumber;
    private final String customerName;
    private final OrderStatus status;
    private final List<String> lines;
    private final BigDecimal total;

    public OrderUpdate(int orderNumber, String customerName, OrderStatus status,
                       List<String> lines, BigDecimal total) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.status = status;
        this.lines = List.copyOf(lines);
        this.total = total;
    }

    public int getOrderNumber() { return orderNumber; }

    public String getCustomerName() { return customerName; }

    public OrderStatus getStatus() { return status; }

    public List<String> getLines() { return lines; }

    public BigDecimal getTotal() { return total; }
}
