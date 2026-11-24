package orderservice;

import order.Order;

/**
 * DECORATOR PATTERN - abstract Decorator.
 * Implements OrderService AND wraps another OrderService; by default it just
 * forwards every call. Concrete decorators add behaviour before/after.
 */
public abstract class OrderServiceDecorator implements OrderService {
    protected final OrderService wrapped;

    protected OrderServiceDecorator(OrderService wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public Order createOrder(String product, int quantity) {
        return wrapped.createOrder(product, quantity);
    }

    @Override
    public Order findOrder(int id) {
        return wrapped.findOrder(id);
    }
}
