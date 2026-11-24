package order;

/** STATE PATTERN - final state: every operation is refused (inherited from BaseOrderState). */
public class CancelledState extends BaseOrderState {
    @Override public String getName() { return "CANCELLED"; }
}
