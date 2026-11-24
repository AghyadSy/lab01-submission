package payment;

public class ExternalPayPalLib {
    private static int nextTransaction = 1001;

    /** @return "SUCCESS:transactionId" or "FAILURE:reason" */
    public String makeTransaction(double value, String currency) {
        if (value > 5000) {
            return "FAILURE:LIMIT_EXCEEDED";
        }
        String txId = "PP-" + (nextTransaction++);
        System.out.printf("  [PayPal SDK] makeTransaction(%.2f, \"%s\") -> %s%n", value, currency, txId);
        return "SUCCESS:" + txId;
    }
}
