package payment;

/** STRATEGY PATTERN - concrete strategy: cash on delivery (adds a fixed courier fee). */
public class CashOnDelivery implements PaymentStrategy {
    private static final double COD_FEE = 5.00;

    @Override
    public boolean pay(double amount) {
        System.out.printf("  [COD] Cash on delivery confirmed: courier will collect $%.2f + $%.2f fee = $%.2f.%n",
                amount, COD_FEE, amount + COD_FEE);
        return true;
    }

    @Override public String getName() { return "Cash on delivery"; }
}
