package order;

/** STATE PATTERN - final state: every operation is refused (inherited from BaseOrderState). */
public class DeliveredState extends BaseOrderState {
    @Override public String getName() { return "DELIVERED"; }
}
