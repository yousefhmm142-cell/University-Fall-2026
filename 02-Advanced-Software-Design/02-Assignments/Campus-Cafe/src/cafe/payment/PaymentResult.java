package cafe.payment;

public class PaymentResult {
    private final boolean approved;
    private final String reference;
    private final String message;

    private PaymentResult(boolean approved, String reference, String message) {
        this.approved = approved;
        this.reference = reference;
        this.message = message;
    }

    public static PaymentResult approved(String reference, String message) {
        return new PaymentResult(true, reference, message);
    }

    public static PaymentResult declined(String message) { return new PaymentResult(false, "", message); }

    public boolean isApproved() { return approved; }

    public String getReference() { return reference; }

    public String getMessage() { return message; }
}
