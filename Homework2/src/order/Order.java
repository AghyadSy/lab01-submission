package order;

import payment.PaymentStrategy;

/**
 * STATE PATTERN - Context.
 * Holds the current OrderState and delegates every operation to it, so the
 * Order itself contains no if/else or switch on its status.
 *
 * STRATEGY PATTERN - Context.
 * Holds the selected PaymentStrategy, which can be replaced at run time
 * with setPaymentStrategy(...).
 */
public class Order {
    private final int id;
    private final String product;
    private final int quantity;
    private final double amount;
    private OrderState state = new PendingState();
    private PaymentStrategy paymentStrategy;

    public Order(int id, String product, int quantity, double amount) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.amount = amount;
    }

    // ---- operations delegated to the current state ----
    public boolean pay()     { return state.pay(this); }
    public boolean ship()    { return state.ship(this); }
    public boolean deliver() { return state.deliver(this); }
    public boolean cancel()  { return state.cancel(this); }

    /** Only the state classes (same package) may change the state. */
    void setState(OrderState newState) {
        System.out.println("  [STATE] Order #" + id + ": " + state.getName() + " -> " + newState.getName());
        this.state = newState;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("  Payment method for order #" + id + " set to: " + paymentStrategy.getName());
    }

    public PaymentStrategy getPaymentStrategy() { return paymentStrategy; }
    public String getStatus()   { return state.getName(); }
    public int getId()          { return id; }
    public String getProduct()  { return product; }
    public int getQuantity()    { return quantity; }
    public double getAmount()   { return amount; }

    @Override
    public String toString() {
        return String.format("Order #%d | %d x %s | $%.2f | payment: %s | status: %s",
                id, quantity, product, amount,
                paymentStrategy == null ? "(none)" : paymentStrategy.getName(), state.getName());
    }
}
