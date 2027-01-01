package cafe.singleton;

/** What the rest of the system needs to know: where the next order number comes from. */
public interface OrderNumberSource {
    int nextNumber();
}
