package s1.lab2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class DatabaseInvoiceStorage implements InvoiceStorage {
    private static final List<String> DATABASE = new ArrayList<>();

    public static void clear() {
        DATABASE.clear();
    }

    @Override
    public void save(Invoice invoice, double total) {
        DATABASE.add(String.format(Locale.US, "%s;%s;%.2f",
                invoice.getNumber(), invoice.getCustomerEmail(), total));
    }

    @Override
    public String getName() {
        return "DATABASE";
    }

    @Override
    public List<String> getSavedRows() {
        return Collections.unmodifiableList(DATABASE);
    }
}
