package order;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** In-memory product catalog (demo data, no database). */
public final class Catalog {
    private static final Map<String, Double> PRICES = new LinkedHashMap<>();

    static {
        PRICES.put("Phone", 600.00);
        PRICES.put("Laptop", 1200.00);
        PRICES.put("Headphones", 80.00);
        PRICES.put("Camera", 450.00);
    }

    private Catalog() { }

    public static Map<String, Double> prices() { return Collections.unmodifiableMap(PRICES); }

    public static double priceOf(String product) {
        Double price = PRICES.get(product);
        if (price == null) throw new IllegalArgumentException("Unknown product: " + product);
        return price;
    }
}
