package orderservice;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import order.Order;

/** DECORATOR PATTERN - concrete decorator: logs every call and its result. */
public class LoggingOrderService extends OrderServiceDecorator {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    public LoggingOrderService(OrderService wrapped) {
        super(wrapped);
    }

    @Override
    public Order createOrder(String product, int quantity) {
        log("createOrder(" + product + ", " + quantity + ") called");
        Order order = super.createOrder(product, quantity);
        log("createOrder -> order #" + order.getId() + String.format(", total $%.2f", order.getAmount()));
        return order;
    }

    @Override
    public Order findOrder(int id) {
        log("findOrder(" + id + ") called");
        Order order = super.findOrder(id);
        log("findOrder -> " + (order == null ? "not found" : "order #" + order.getId()));
        return order;
    }

    private void log(String message) {
        System.out.println("  [LOG " + LocalTime.now().format(TIME) + "] " + message);
    }
}
