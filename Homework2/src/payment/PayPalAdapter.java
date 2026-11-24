package payment;

/**
 * ADAPTER PATTERN - Adapter.
 * Implements our PaymentStrategy (Target) and translates each call into the
 * ExternalPayPalLib (Adaptee) API. Thanks to it, PayPal becomes a third
 * payment strategy and the rest of the code never knows an adapter is involved.
 */
public class PayPalAdapter implements PaymentStrategy {
    private static final String CURRENCY = "USD";
    private final ExternalPayPalLib payPal;
    private final String payerEmail;

    public PayPalAdapter(ExternalPayPalLib payPal, String payerEmail) {
        this.payPal = payPal;
        this.payerEmail = payerEmail;
    }

    @Override
    public boolean pay(double amount) {
        System.out.printf("  [PAYPAL] Paying $%.2f from PayPal account %s%n", amount, payerEmail);
        String result = payPal.makeTransaction(amount, CURRENCY);   // translate the call
        boolean ok = result.startsWith("SUCCESS");                   // translate the result
        if (!ok) {
            System.out.println("  [PAYPAL] Rejected by PayPal: " + result.substring(result.indexOf(':') + 1));
        }
        return ok;
    }

    @Override public String getName() { return "PayPal"; }
}
