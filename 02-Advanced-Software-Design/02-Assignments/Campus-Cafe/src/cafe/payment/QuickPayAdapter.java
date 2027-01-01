package cafe.payment;

import cafe.vendor.QuickPayGateway;
import java.math.BigDecimal;

/**
 * Adapter (object adapter): looks like a PaymentProcessor and delegates to QuickPayGateway.
 * All knowledge about agorot and text codes stays inside this class.
 */
public class QuickPayAdapter implements PaymentProcessor {
    private final QuickPayGateway gateway;
    private final String cardNumber;

    public QuickPayAdapter(QuickPayGateway gateway, String cardNumber) {
        this.gateway = gateway;
        this.cardNumber = cardNumber;
    }

    @Override public String getName() { return "Card (QuickPay)"; }

    @Override public PaymentResult pay(BigDecimal amount) {
        long agorot = amount.movePointRight(2).longValueExact();
        String answer = gateway.submitCharge(cardNumber, agorot);
        if (answer.startsWith("OK:")) {
            return PaymentResult.approved(answer.substring(3), "card accepted");
        }
        return PaymentResult.declined(explain(answer));
    }

    private String explain(String answer) {
        switch (answer) {
            case "ERR:INVALID_CARD":       return "the card number must have 16 digits";
            case "ERR:INSUFFICIENT_FUNDS": return "the card has insufficient funds";
            default:                       return "card refused (" + answer + ")";
        }
    }

    @Override public boolean refund(String reference) { return gateway.reverseCharge(reference) == 1; }
}
