package order;

/**
 * STATE PATTERN - State interface.
 * Every operation that can be requested on an order. Each method returns
 * true if the transition happened, false if it was refused.
 */
public interface OrderState {
    boolean pay(Order order);
    boolean ship(Order order);
    boolean deliver(Order order);
    boolean cancel(Order order);
    String getName();
}
