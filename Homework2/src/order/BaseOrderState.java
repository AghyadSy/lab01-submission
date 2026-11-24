package order;

/**
 * STATE PATTERN - common base for the concrete states.
 * By default every operation is NOT allowed: it prints a clear error and
 * keeps the current state. Each concrete state overrides only the
 * operations that are valid for it.
 */
public abstract class BaseOrderState implements OrderState {

    protected boolean reject(Order order, String operation) {
        System.out.println("  [ERROR] Cannot " + operation + " order #" + order.getId()
                + ": order is " + getName() + ". Transition refused.");
        return false;
    }

    @Override public boolean pay(Order order)     { return reject(order, "pay"); }
    @Override public boolean ship(Order order)    { return reject(order, "ship"); }
    @Override public boolean deliver(Order order) { return reject(order, "deliver"); }
    @Override public boolean cancel(Order order)  { return reject(order, "cancel"); }
}
