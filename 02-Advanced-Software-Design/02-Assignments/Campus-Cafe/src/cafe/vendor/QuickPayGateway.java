package cafe.vendor;

import java.util.HashMap;
import java.util.Map;

/**
 * Adaptee: stands in for a third-party library. We pretend we cannot edit this class.
 * It counts in agorot (1 ILS = 100), uses a card number on every call and answers with text codes.
 */
public class QuickPayGateway {
    private final Map<String, Long> charges = new HashMap<>();
    private int lastId = 9000;

    /** Returns "OK:transactionId" or "ERR:reason". */
    public String submitCharge(String cardNumber, long amountInAgorot) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            return "ERR:INVALID_CARD";
        }
        if (cardNumber.endsWith("0000")) {
            return "ERR:INSUFFICIENT_FUNDS";
        }
        String id = "QP" + (++lastId);
        charges.put(id, amountInAgorot);
        return "OK:" + id;
    }

    /** Returns 1 if the charge was reversed and 0 if the id is unknown or already reversed. */
    public int reverseCharge(String transactionId) { return charges.remove(transactionId) == null ? 0 : 1; }
}
