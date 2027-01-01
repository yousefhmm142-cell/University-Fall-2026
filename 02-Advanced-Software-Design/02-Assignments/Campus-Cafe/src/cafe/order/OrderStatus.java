package cafe.order;

/** The order workflow. The allowed moves are kept in one place so no screen can skip a step. */
public enum OrderStatus {
    DRAFT, PAID, PREPARING, READY, COLLECTED, CANCELLED;

    public boolean canMoveTo(OrderStatus next) {
        switch (this) {
            case DRAFT:     return next == PAID;
            case PAID:      return next == PREPARING || next == CANCELLED;
            case PREPARING: return next == READY;
            case READY:     return next == COLLECTED;
            default:        return false;
        }
    }

    public boolean isFinished() { return this == COLLECTED || this == CANCELLED; }
}
