package checkout;

import order.Order;

/** FACADE PATTERN - subsystem service: notifies the customer. */
public class NotificationService {

    public void notifyCustomer(Order order, String message) {
        System.out.println("  [NOTIFY] To customer of order #" + order.getId() + ": " + message);
    }
}
