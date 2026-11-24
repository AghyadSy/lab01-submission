package order;

/** STATE PATTERN - concrete state: payment received, waiting for shipment. */
public class PaidState extends BaseOrderState {

    @Override
    public boolean ship(Order order) {
        System.out.println("  Order #" + order.getId() + " handed to the courier.");
        order.setState(new ShippedState());
        return true;
    }

    @Override
    public boolean cancel(Order order) {
        System.out.printf("  Order #%d cancelled after payment - refund of $%.2f issued via %s.%n",
                order.getId(), order.getAmount(), order.getPaymentStrategy().getName());
        order.setState(new CancelledState());
        return true;
    }

    @Override public String getName() { return "PAID"; }
}
