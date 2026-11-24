package payment;

/** STRATEGY PATTERN - concrete strategy: bank card. Declines amounts above the card limit. */
public class CardPayment implements PaymentStrategy {
    private final String cardNumber;
    private final double limit;

    public CardPayment(String cardNumber, double limit) {
        this.cardNumber = cardNumber;
        this.limit = limit;
    }

    @Override
    public boolean pay(double amount) {
        String masked = "**** " + cardNumber.substring(cardNumber.length() - 4);
        if (amount > limit) {
            System.out.printf("  [CARD] Card %s DECLINED: $%.2f exceeds the card limit of $%.2f.%n",
                    masked, amount, limit);
            return false;
        }
        System.out.printf("  [CARD] Charged $%.2f to card %s (no fee). Approved instantly.%n", amount, masked);
        return true;
    }

    @Override public String getName() { return "Bank card"; }
}
