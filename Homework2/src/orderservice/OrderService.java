package orderservice;

import order.Order;

/**
 * DECORATOR PATTERN - Component interface.
 * Both the real service and every decorator implement it, so a client
 * cannot tell whether it holds a plain or a decorated service.
 */
public interface OrderService {
    Order createOrder(String product, int quantity);

    Order findOrder(int id);
}
