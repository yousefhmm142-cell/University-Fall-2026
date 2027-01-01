package cafe.facade;

import cafe.decorator.MenuItem;
import cafe.order.Order;
import java.math.BigDecimal;

/** Subsystem class: turns a paid order into text. */
public class ReceiptPrinter {
    private static final String LINE = "----------------------------------------------------\n";

    public String print(Order order, String paymentName, String reference) {
        StringBuilder text = new StringBuilder(LINE);
        text.append("CAMPUS CAFE   Order #").append(order.getNumber())
            .append("   ").append(order.getCustomerName()).append('\n').append(LINE);
        for (MenuItem item : order.getItems()) {
            text.append(row(item.getDescription(), item.cost()));
        }
        text.append(LINE).append(row("Subtotal", order.getSubtotal()));
        text.append(row(order.getDiscountName(), order.getDiscount().negate()));
        text.append(row("TOTAL (ILS)", order.getTotal()));
        text.append("Paid by ").append(paymentName).append(", ref ").append(reference).append('\n');
        return text.append(LINE).toString();
    }

    private String row(String label, BigDecimal amount) {
        // Amounts go in as text, so the digits are the same on every computer language.
        return String.format("%-42s%10s%n", label, amount.toPlainString());
    }
}
