package order;

import payment.PaymentStrategy;

/** STATE PATTERN - concrete state: order created, waiting for payment. */
public class PendingState extends BaseOrderState {

    @Override
    public boolean pay(Order order) {
        PaymentStrategy strategy = order.getPaymentStrategy();
        if (strategy == null) {
            System.out.println("  [ERROR] Cannot pay order #" + order.getId()
                    + ": no payment method selected.");
            return false;
        }
        // STRATEGY PATTERN: the state does not know (or care) which payment method this is.
        boolean paid = strategy.pay(order.getAmount());
        if (!paid) {
            System.out.println("  [PAYMENT] Payment failed - order #" + order.getId() + " stays PENDING.");
            return false;
        }
        order.setState(new PaidState());
        return true;
    }

    @Override
    public boolean cancel(Order order) {
        System.out.println("  Order #" + order.getId() + " cancelled before payment.");
        order.setState(new CancelledState());
        return true;
    }

    @Override public String getName() { return "PENDING"; }
}
