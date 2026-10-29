package s1.lab1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Invoice {
    private final String number;
    private final String customerEmail;
    private final List<InvoiceItem> items;

    public static final List<String> DATABASE = new ArrayList<>();
    public static final List<String> FILES = new ArrayList<>();

    public Invoice(String number, String customerEmail) {
        this.number = number;
        this.customerEmail = customerEmail;
        this.items = new ArrayList<>();
    }

    public void addItem(String name, double price, int qty) {
        items.add(new InvoiceItem(name, price, qty));
    }

    public List<InvoiceItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double calculateTotal() {
        double subtotal = 0.0;
        for (InvoiceItem item : items) {
            subtotal += item.getPrice() * item.getQty();
        }

        if (subtotal > 1000.0) {
            subtotal *= 0.95;
        }

        return subtotal * 1.15;
    }

    public String printInvoice() {
        StringBuilder text = new StringBuilder();
        text.append("INVOICE ").append(number).append(System.lineSeparator());

        for (InvoiceItem item : items) {
            double lineTotal = item.getPrice() * item.getQty();
            text.append(String.format(Locale.US, "%s x%d = %.2f%n",
                    item.getName(), item.getQty(), lineTotal));
        }

        text.append(String.format(Locale.US, "TOTAL: %.2f", calculateTotal()));
        String result = text.toString();
        System.out.println(result);
        return result;
    }

    public void saveToDatabase(String type) {
        String row = String.format(Locale.US, "%s;%s;%.2f",
                number, customerEmail, calculateTotal());

        if ("DATABASE".equals(type)) {
            DATABASE.add(row);
        } else {
            FILES.add(row);
        }
    }

    public String sendEmail() {
        String invoiceText = printInvoice();
        String message = "To: " + customerEmail + System.lineSeparator()
                + "Subject: Invoice " + number + System.lineSeparator()
                + System.lineSeparator()
                + invoiceText;
        System.out.println("Sending email...");
        return message;
    }

    public String sendwhatsapp() {
        String invoiceText = printInvoice();
        String message = "To: sendwhatsapp" + System.lineSeparator()
                + "Subject: Invoice " + number + System.lineSeparator()
                + System.lineSeparator()
                + invoiceText;
        System.out.println("Sending sendwhatsapp...");
        return message;
    }
}
