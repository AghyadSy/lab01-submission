package orderservice;

import java.util.HashMap;
import java.util.Map;

import order.Order;

/**
 * DECORATOR PATTERN - concrete decorator: caches orders in memory so repeated
 * findOrder(id) calls do not hit the (slow) underlying storage again.
 */
public class CachingOrderService extends OrderServiceDecorator {
    private final Map<Integer, Order> cache = new HashMap<>();

    public CachingOrderService(OrderService wrapped) {
        super(wrapped);
    }

    @Override
    public Order findOrder(int id) {
        Order cached = cache.get(id);
        if (cached != null) {
            System.out.println("  [CACHE] HIT for order #" + id + " - storage not touched.");
            return cached;
        }
        System.out.println("  [CACHE] MISS for order #" + id + ".");
        Order order = super.findOrder(id);
        if (order != null) {
            cache.put(id, order);
        }
        return order;
    }
}
