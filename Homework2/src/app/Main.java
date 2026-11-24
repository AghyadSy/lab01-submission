package app;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Supplier;

import checkout.CheckoutFacade;
import checkout.InventoryService;
import checkout.NotificationService;
import checkout.ShippingService;
import order.Catalog;
import order.Order;
import orderservice.CachingOrderService;
import orderservice.InMemoryOrderService;
import orderservice.LoggingOrderService;
import orderservice.OrderService;
import payment.CardPayment;
import payment.CashOnDelivery;
import payment.ExternalPayPalLib;
import payment.PayPalAdapter;
import payment.PaymentStrategy;

/**
 * Console client of the "Simple Order Management System".
 * It only talks to: OrderService (decorated), Order, PaymentStrategy and CheckoutFacade.
 */
public class Main {

    /** A payment choice shown in the menu. A factory instead of if/else or switch. */
    private record PaymentOption(String label, Supplier<PaymentStrategy> factory) { }

    private final Scanner in = new Scanner(System.in);
    private final boolean echoInput = System.console() == null;   // echo input when it is piped from a file

    // DECORATOR: the original service wrapped by caching, then by logging.
    private final OrderService orderService =
            new LoggingOrderService(new CachingOrderService(new InMemoryOrderService()));

    // FACADE: Main only knows this one object for the checkout workflow.
    private final CheckoutFacade checkout =
            new CheckoutFacade(new InventoryService(), new ShippingService(), new NotificationService());

    // STRATEGY (+ ADAPTER for PayPal): key -> how to build the strategy.
    private final Map<String, PaymentOption> paymentOptions = new LinkedHashMap<>();

    private Order current;

    public Main() {
        ExternalPayPalLib payPalSdk = new ExternalPayPalLib();
        paymentOptions.put("1", new PaymentOption("Bank card (limit $1000)",
                () -> new CardPayment("4111111111111111", 1000)));
        paymentOptions.put("2", new PaymentOption("Cash on delivery (+$5 fee)",
                CashOnDelivery::new));
        paymentOptions.put("3", new PaymentOption("PayPal",
                () -> new PayPalAdapter(payPalSdk, "customer@example.com")));
    }

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("==============================================");
        System.out.println("   Simple Order Management System (Homework2)");
        System.out.println("==============================================");
        while (true) {
            printMenu();
            String choice = ask("Choose an option: ");
            if (choice == null || choice.equals("8")) {
                System.out.println("Goodbye!");
                return;
            }
            switch (choice) {
                case "1" -> createOrder();
                case "2" -> choosePayment();
                case "3" -> withOrder(Order::pay);
                case "4" -> withOrder(Order::ship);
                case "5" -> withOrder(Order::deliver);
                case "6" -> withOrder(Order::cancel);
                case "7" -> showStatus();
                case "9" -> withOrder(checkout::placeOrder);
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("Current: " + (current == null ? "(no order yet)" : current));
        System.out.println("1) Create order  2) Choose payment  3) Pay  4) Ship  5) Deliver  6) Cancel"
                + "  7) Show status  8) Exit  9) Checkout (Facade)");
    }

    private void createOrder() {
        List<String> products = new ArrayList<>(Catalog.prices().keySet());
        for (int i = 0; i < products.size(); i++) {
            System.out.printf("  %d) %-11s $%8.2f%n", i + 1, products.get(i), Catalog.priceOf(products.get(i)));
        }
        try {
            int index = Integer.parseInt(ask("  Product number: ")) - 1;
            int quantity = Integer.parseInt(ask("  Quantity: "));
            if (index < 0 || index >= products.size() || quantity <= 0) {
                System.out.println("  Invalid product or quantity.");
                return;
            }
            current = orderService.createOrder(products.get(index), quantity);
            System.out.println("  Created: " + current);
        } catch (NumberFormatException e) {
            System.out.println("  Please enter a number.");
        }
    }

    private void choosePayment() {
        if (current == null) {
            System.out.println("  Create an order first.");
            return;
        }
        paymentOptions.forEach((key, option) -> System.out.println("  " + key + ") " + option.label()));
        PaymentOption option = paymentOptions.get(ask("  Payment method: "));
        if (option == null) {
            System.out.println("  Invalid payment method.");
            return;
        }
        // The strategy is swapped at run time; nobody below this line checks which one it is.
        current.setPaymentStrategy(option.factory().get());
    }

    private void showStatus() {
        String input = ask("  Order id (Enter = current): ");
        try {
            int id = (input == null || input.isBlank())
                    ? (current == null ? -1 : current.getId())
                    : Integer.parseInt(input.trim());
            Order order = orderService.findOrder(id);   // goes through Logging -> Caching -> storage
            if (order == null) {
                System.out.println("  Order not found.");
                return;
            }
            current = order;
            System.out.println("  " + order);
        } catch (NumberFormatException e) {
            System.out.println("  Please enter a number.");
        }
    }

    private void withOrder(java.util.function.Consumer<Order> action) {
        if (current == null) {
            System.out.println("  Create an order first.");
            return;
        }
        action.accept(current);
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) {
            System.out.println();
            return null;
        }
        String line = in.nextLine().trim();
        if (echoInput) {
            System.out.println(line);
        }
        return line;
    }
}
