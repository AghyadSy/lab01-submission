package s1.lab1;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Invoice.DATABASE.clear();
        Invoice.FILES.clear();

        Invoice first = new Invoice("INV-1", "lina@uni.edu");
        first.addItem("Book", 100.0, 2);
        runInvoice(first, "DATABASE");

        System.out.println("---");

        Invoice second = new Invoice("INV-2", "omar@uni.edu");
        second.addItem("Laptop", 1200.0, 1);
        runInvoice(second, "FILES");
    }

    private static void runInvoice(Invoice invoice, String storageType) {
        invoice.printInvoice();
        invoice.saveToDatabase(storageType);

        if ("DATABASE".equals(storageType)) {
            System.out.println("DATABASE: " + Invoice.DATABASE);
        } else {
            System.out.println("FILES: " + Invoice.FILES);
        }

        invoice.sendEmail();
        invoice.sendwhatsapp();
        System.out.printf(Locale.US, "TOTAL VALUE: %.2f%n", invoice.calculateTotal());
    }
}
