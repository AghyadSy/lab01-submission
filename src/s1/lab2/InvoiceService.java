package s1.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class InvoiceService {
    private final InvoiceCalculator calculator;
    private final InvoiceFormatter formatter;
    private final InvoiceStorage storage;
    private final List<InvoiceSender> senders;

    public InvoiceService(
            InvoiceCalculator calculator,
            InvoiceFormatter formatter,
            InvoiceStorage storage,
            List<InvoiceSender> senders) {
        this.calculator = calculator;
        this.formatter = formatter;
        this.storage = storage;
        this.senders = new ArrayList<InvoiceSender>(senders);
    }

    public void issueInvoice(Invoice invoice) {
        double total = calculator.calculateTotal(invoice);

        System.out.println(formatter.format(invoice));

        storage.save(invoice, total);
        System.out.println(storage.getName() + ": " + storage.getSavedRows());

        for (InvoiceSender sender : senders) {
            sender.send(invoice);
        }

        System.out.printf(Locale.US, "TOTAL VALUE: %.2f%n", total);
    }
}
