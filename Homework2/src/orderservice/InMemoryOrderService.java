package orderservice;

import java.util.HashMap;
import java.util.Map;

import order.Catalog;
import order.Order;

/**
 * DECORATOR PATTERN - Concrete Component.
 * The original order service. It knows nothing about logging or caching and
 * is never modified to add them.
 */
public class InMemoryOrderService implements OrderService {
    private final Map<Integer, Order> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public Order createOrder(String product, int quantity) {
        double amount = Catalog.priceOf(product) * quantity;
        Order order = new Order(nextId++, product, quantity, amount);
        storage.put(order.getId(), order);
        return order;
    }

    @Override
    public Order findOrder(int id) {
        System.out.println("  [STORAGE] Loading order #" + id + " from storage (slow lookup)...");
        return storage.get(id);
    }
}
