package cafe.facade;

public class CheckoutResult {
    private final boolean successful;
    private final String message;
    private final String receipt;

    private CheckoutResult(boolean successful, String message, String receipt) {
        this.successful = successful;
        this.message = message;
        this.receipt = receipt;
    }

    static CheckoutResult success(String message, String receipt) {
        return new CheckoutResult(true, message, receipt);
    }

    static CheckoutResult failure(String message) { return new CheckoutResult(false, message, ""); }

    public boolean isSuccessful() { return successful; }

    public String getMessage() { return message; }

    public String getReceipt() { return receipt; }
}
