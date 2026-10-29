package s1.lab2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class FileInvoiceStorage implements InvoiceStorage {
    private static final List<String> FILES = new ArrayList<>();

    public static void clear() {
        FILES.clear();
    }

    @Override
    public void save(Invoice invoice, double total) {
        FILES.add(String.format(Locale.US, "%s;%s;%.2f",
                invoice.getNumber(), invoice.getCustomerEmail(), total));
    }

    @Override
    public String getName() {
        return "FILES";
    }

    @Override
    public List<String> getSavedRows() {
        return Collections.unmodifiableList(FILES);
    }
}
