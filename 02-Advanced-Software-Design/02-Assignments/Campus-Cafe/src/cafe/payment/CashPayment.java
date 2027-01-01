package cafe.payment;

import java.math.BigDecimal;

/** Our own class, so it implements the interface directly and needs no adapter. */
public class CashPayment implements PaymentProcessor {
    private final BigDecimal received;

    public CashPayment(BigDecimal received) { this.received = received; }

    @Override public String getName() { return "Cash"; }

    @Override public PaymentResult pay(BigDecimal amount) {
        if (received.compareTo(amount) < 0) {
            return PaymentResult.declined("not enough cash, " + amount + " ILS needed");
        }
        return PaymentResult.approved("CASH", "change " + received.subtract(amount).setScale(2) + " ILS");
    }

    /** The cashier can always hand the money back. */
    @Override public boolean refund(String reference) { return true; }
}
