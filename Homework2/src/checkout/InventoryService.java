package checkout;

import java.util.HashMap;
import java.util.Map;

/** FACADE PATTERN - subsystem service: stock levels (in-memory demo data). */
public class InventoryService {
    private final Map<String, Integer> stock = new HashMap<>();

    public InventoryService() {
        stock.put("Phone", 10);
        stock.put("Laptop", 3);
        stock.put("Headphones", 25);
        stock.put("Camera", 0);   // out of stock, to show a failed checkout
    }

    public boolean isAvailable(String product, int quantity) {
        int available = stock.getOrDefault(product, 0);
        boolean ok = available >= quantity;
        System.out.println("  [INVENTORY] " + product + ": requested " + quantity + ", in stock " + available
                + (ok ? " -> OK" : " -> NOT ENOUGH STOCK"));
        return ok;
    }

    public void reserve(String product, int quantity) {
        stock.merge(product, -quantity, Integer::sum);
        System.out.println("  [INVENTORY] Reserved " + quantity + " x " + product
                + " (left: " + stock.get(product) + ")");
    }

    public int stockOf(String product) {
        return stock.getOrDefault(product, 0);
    }
}
