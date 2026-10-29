package s1.lab2;

import java.util.Locale;

public class InvoiceFormatter {
    private final InvoiceCalculator calculator;

    public InvoiceFormatter(InvoiceCalculator calculator) {
        this.calculator = calculator;
    }

    public String format(Invoice invoice) {
        StringBuilder text = new StringBuilder();
        text.append("INVOICE ").append(invoice.getNumber()).append(System.lineSeparator());

        for (InvoiceItem item : invoice.getItems()) {
            double lineTotal = item.getPrice() * item.getQty();
            text.append(String.format(Locale.US, "%s x%d = %.2f%n",
                    item.getName(), item.getQty(), lineTotal));
        }

        text.append(String.format(Locale.US, "TOTAL: %.2f", calculator.calculateTotal(invoice)));
        return text.toString();
    }
}
