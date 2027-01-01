package cafe.payment;

import java.math.BigDecimal;

/** Target: the only payment interface the cafe knows. */
public interface PaymentProcessor {
    String getName();

    PaymentResult pay(BigDecimal amount);

    boolean refund(String reference);
}
