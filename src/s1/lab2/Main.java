package s1.lab2;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        DatabaseInvoiceStorage.clear();
        FileInvoiceStorage.clear();

        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoiceFormatter formatter = new InvoiceFormatter(calculator);
        List<InvoiceSender> senders = Arrays.asList(
                new EmailInvoiceSender(formatter),
                new WhatsappInvoiceSender(formatter));

        Invoice first = new Invoice("INV-1", "lina@uni.edu");
        first.addItem("Book", 100.0, 2);
        InvoiceService databaseService = new InvoiceService(
                calculator,
                formatter,
                new DatabaseInvoiceStorage(),
                senders);
        databaseService.issueInvoice(first);

        System.out.println("---");

        Invoice second = new Invoice("INV-2", "omar@uni.edu");
        second.addItem("Laptop", 1200.0, 1);
        InvoiceService fileService = new InvoiceService(
                calculator,
                formatter,
                new FileInvoiceStorage(),
                senders);
        fileService.issueInvoice(second);
    }
}
