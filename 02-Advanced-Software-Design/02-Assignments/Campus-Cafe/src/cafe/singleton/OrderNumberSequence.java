package cafe.singleton;

/**
 * Singleton: the one and only counter for order numbers.
 * Created eagerly, because every run of the cafe needs it. The JVM builds it while
 * loading the class, so two threads can never create two of them.
 */
public final class OrderNumberSequence implements OrderNumberSource {
    private static final OrderNumberSequence UNIQUE_INSTANCE = new OrderNumberSequence();

    private int last = 100;

    private OrderNumberSequence() { }

    public static OrderNumberSequence getInstance() { return UNIQUE_INSTANCE; }

    /** One instance is not enough: "add one and read" must also happen as a single step. */
    @Override public synchronized int nextNumber() {
        last++;
        return last;
    }
}
