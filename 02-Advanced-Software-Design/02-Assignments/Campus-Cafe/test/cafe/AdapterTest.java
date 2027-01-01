package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.payment.*;
import cafe.vendor.QuickPayGateway;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class AdapterTest {
    private static final String GOOD_CARD = "4111111111111111";

    @Test void shekelsAreConvertedToAgorot() {
        long[] received = new long[1];
        QuickPayGateway spy = new QuickPayGateway() {
            @Override public String submitCharge(String cardNumber, long amountInAgorot) {
                received[0] = amountInAgorot;
                return "OK:X1";
            }
        };
        PaymentResult result = new QuickPayAdapter(spy, GOOD_CARD).pay(new BigDecimal("23.37"));
        assertEquals(2337, received[0]);
        assertTrue(result.isApproved());
        assertEquals("X1", result.getReference());
    }

    @Test void vendorErrorCodesBecomeReadableMessages() {
        QuickPayGateway gateway = new QuickPayGateway();
        assertEquals("the card number must have 16 digits",
                new QuickPayAdapter(gateway, "123").pay(BigDecimal.TEN).getMessage());
        assertEquals("the card has insufficient funds",
                new QuickPayAdapter(gateway, "1234123412340000").pay(BigDecimal.TEN).getMessage());
    }

    @Test void aChargeCanBeRefundedOnlyOnce() {
        PaymentProcessor card = new QuickPayAdapter(new QuickPayGateway(), GOOD_CARD);
        String reference = card.pay(BigDecimal.TEN).getReference();
        assertTrue(card.refund(reference));
        assertFalse(card.refund(reference));
    }

    @Test void cashUsesTheSameInterface() {
        PaymentProcessor cash = new CashPayment(new BigDecimal("10"));
        assertEquals("change 2.00 ILS", cash.pay(new BigDecimal("8.00")).getMessage());
        assertFalse(cash.pay(new BigDecimal("10.01")).isApproved());
    }
}
