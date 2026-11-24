package checkout;

import order.Order;

/**
 * FACADE PATTERN - Facade.
 * One simple method, placeOrder(order), hides the whole checkout workflow:
 * inventory check -> payment (through the order's PaymentStrategy)
 * -> shipping -> notification, updating the order state on the way.
 * Main calls this once and never touches the subsystem services.
 */
public class CheckoutFacade {
    private final InventoryService inventory;
    private final ShippingService shipping;
    private final NotificationService notification;

    public CheckoutFacade(InventoryService inventory, ShippingService shipping,
                          NotificationService notification) {
        this.inventory = inventory;
        this.shipping = shipping;
        this.notification = notification;
    }

    public boolean placeOrder(Order order) {
        System.out.println("  ---- Checkout started for order #" + order.getId() + " ----");

        // 1) Inventory
        if (!inventory.isAvailable(order.getProduct(), order.getQuantity())) {
            notification.notifyCustomer(order, "Sorry, " + order.getProduct() + " is out of stock.");
            System.out.println("  ---- Checkout FAILED (stock) ----");
            return false;
        }

        // 2) Payment - Order -> State (PENDING) -> selected PaymentStrategy
        if (!order.pay()) {
            notification.notifyCustomer(order, "Payment was not completed, please choose another method.");
            System.out.println("  ---- Checkout FAILED (payment) ----");
            return false;
        }
        inventory.reserve(order.getProduct(), order.getQuantity());

        // 3) Shipping
        String tracking = shipping.arrangeShipment(order);
        order.ship();

        // 4) Notification
        notification.notifyCustomer(order, "Your order is on its way! Tracking number: " + tracking);
        System.out.println("  ---- Checkout COMPLETED, order #" + order.getId() + " is " + order.getStatus() + " ----");
        return true;
    }
}
