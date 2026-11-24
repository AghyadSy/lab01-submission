package order;

/** STATE PATTERN - concrete state: on the way to the customer (can no longer be cancelled). */
public class ShippedState extends BaseOrderState {

    @Override
    public boolean deliver(Order order) {
        System.out.println("  Order #" + order.getId() + " delivered to the customer.");
        order.setState(new DeliveredState());
        return true;
    }

    @Override public String getName() { return "SHIPPED"; }
}
