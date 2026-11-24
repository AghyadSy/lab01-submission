package checkout;

import order.Order;

/** FACADE PATTERN - subsystem service: books a courier and returns a tracking number. */
public class ShippingService {
    private int nextTracking = 5001;

    public String arrangeShipment(Order order) {
        String tracking = "TRK-" + (nextTracking++);
        System.out.println("  [SHIPPING] Courier booked for order #" + order.getId()
                + " (" + order.getQuantity() + " x " + order.getProduct() + "), tracking " + tracking);
        return tracking;
    }
}
