package payment;

/**
 * STRATEGY PATTERN - Strategy interface.
 * (Also the TARGET interface of the Adapter pattern.)
 * The rest of the system only ever talks to this interface.
 */
public interface PaymentStrategy {
    /** @return true if the payment succeeded. */
    boolean pay(double amount);

    String getName();
}
