package cafe.ui;

import cafe.decorator.MenuItem;
import cafe.facade.CheckoutFacade;
import cafe.facade.CheckoutResult;
import cafe.facade.Inventory;
import cafe.menu.Extra;
import cafe.menu.MenuSection;
import cafe.observer.CashierScreen;
import cafe.observer.CustomerApp;
import cafe.observer.KitchenScreen;
import cafe.order.Order;
import cafe.order.OrderDesk;
import cafe.order.OrderStatus;
import cafe.payment.CashPayment;
import cafe.payment.PaymentProcessor;
import cafe.payment.QuickPayAdapter;
import cafe.strategy.DiscountStrategy;
import cafe.vendor.QuickPayGateway;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Reads what the user types, calls the system and prints the answer. No business rules here. */
public class CafeConsole {
    private final Scanner in;
    private final PrintStream out;
    private final MenuSection menu;
    private final List<DiscountStrategy> discounts;
    private final OrderDesk desk;
    private final CheckoutFacade checkout;
    private final Inventory inventory;
    private final QuickPayGateway gateway;
    private final KitchenScreen kitchen;
    private final CashierScreen cashier;
    /** One app per customer name, so nobody reads another customer's messages. */
    private final Map<String, CustomerApp> apps = new HashMap<>();

    public CafeConsole(Scanner in, PrintStream out, MenuSection menu, List<DiscountStrategy> discounts,
                       OrderDesk desk, CheckoutFacade checkout, Inventory inventory,
                       QuickPayGateway gateway, KitchenScreen kitchen, CashierScreen cashier) {
        this.in = in;
        this.out = out;
        this.menu = menu;
        this.discounts = discounts;
        this.desk = desk;
        this.checkout = checkout;
        this.inventory = inventory;
        this.gateway = gateway;
        this.kitchen = kitchen;
        this.cashier = cashier;
    }

    public void run() {
        try {
            mainLoop();
        } catch (NoSuchElementException endOfInput) {
            out.println("\nInput closed.");
        }
        out.println("Goodbye!");
    }

    private void mainLoop() {
        while (true) {
            out.println("\n=== CAMPUS CAFE ===");
            out.println("1. Customer: new order");
            out.println("2. Customer: my messages");
            out.println("3. Staff: kitchen and orders");
            out.println("4. Staff: cashier and stock");
            out.println("0. Exit");
            switch (askNumber("Choose", 0, 4)) {
                case 1: newOrder(); break;
                case 2: showMessages(); break;
                case 3: manageOrders(); break;
                case 4: showCashierAndStock(); break;
                default: return;
            }
        }
    }

    // ---------- customer ----------

    private void newOrder() {
        String name = askName();
        Order order = desk.openOrder(name, apps.computeIfAbsent(name, key -> new CustomerApp()));
        while (true) {
            showBasket(order);
            out.println("1. Add item   2. Remove item   3. Choose discount   4. Pay   0. Leave");
            switch (askNumber("Choose", 0, 4)) {
                case 1: addItem(order); break;
                case 2: removeItem(order); break;
                case 3: chooseDiscount(order); break;
                case 4:
                    if (pay(order)) {
                        return;
                    }
                    break;
                default: return;
            }
        }
    }

    private void addItem(Order order) {
        printSection(menu, 0, 1);
        List<MenuItem> items = menu.allItems();
        int choice = askNumber("Item number (0 to go back)", 0, items.size());
        if (choice == 0) {
            return;
        }
        MenuItem item = items.get(choice - 1);
        List<Extra> extras = Extra.availableFor(item);
        while (true) {
            out.println("  " + item.getDescription() + " = " + item.cost());
            for (int i = 0; i < extras.size(); i++) {
                out.println("  " + (i + 1) + ". " + extras.get(i).getLabel());
            }
            int extra = askNumber("Add an extra (0 when done)", 0, extras.size());
            if (extra == 0) {
                break;
            }
            item = extras.get(extra - 1).addTo(item);
        }
        order.addItem(item);
    }

    /** Prints the tree and returns the next free number, so items are numbered like allItems(). */
    private int printSection(MenuSection section, int depth, int number) {
        out.println("  ".repeat(depth) + section.getName());
        for (MenuItem item : section.getItems()) {
            out.println("  ".repeat(depth + 1) + number + ". " + item.getDescription() + "  " + item.cost());
            number++;
        }
        for (MenuSection subsection : section.getSubsections()) {
            number = printSection(subsection, depth + 1, number);
        }
        return number;
    }

    private void removeItem(Order order) {
        int choice = askNumber("Line to remove (0 to go back)", 0, order.getItems().size());
        if (choice > 0) {
            order.removeItem(choice - 1);
        }
    }

    private void chooseDiscount(Order order) {
        for (int i = 0; i < discounts.size(); i++) {
            out.println("  " + (i + 1) + ". " + discounts.get(i).getName());
        }
        order.setDiscountStrategy(discounts.get(askNumber("Discount", 1, discounts.size()) - 1));
    }

    private boolean pay(Order order) {
        out.println("  1. Cash   2. Card   0. Back");
        int choice = askNumber("Pay by", 0, 2);
        if (choice == 0) {
            return false;
        }
        PaymentProcessor processor = choice == 1
                ? new CashPayment(askAmount("Cash given"))
                : new QuickPayAdapter(gateway, ask("Card number (simulation, 16 digits)"));
        CheckoutResult result = checkout.checkout(order, processor);
        out.println(result.isSuccessful() ? "Paid: " + result.getMessage() : "Not paid: " + result.getMessage());
        out.print(result.getReceipt());
        return result.isSuccessful();
    }

    private void showBasket(Order order) {
        out.println("\nOrder #" + order.getNumber() + " for " + order.getCustomerName());
        int line = 1;
        for (MenuItem item : order.getItems()) {
            out.println("  " + line++ + ") " + item.getDescription() + "  " + item.cost());
        }
        out.println("  Subtotal " + order.getSubtotal() + "  -  " + order.getDiscount()
                + " [" + order.getDiscountName() + "]  =  " + order.getTotal() + " ILS");
    }

    private void showMessages() {
        String name = askName();
        CustomerApp app = apps.get(name);
        if (app == null) {
            out.println("No orders for " + name + " yet.");
            return;
        }
        out.println("--- Messages for " + name + " ---");
        app.getMessages().forEach(out::println);
        if (askNumber("1. Stop messages for my active orders   0. Back", 0, 1) == 1) {
            for (Order order : desk.activeOrders()) {
                if (order.getCustomerName().equals(name)) {
                    order.removeObserver(app);
                }
            }
            out.println("You will not get more messages for these orders.");
        }
    }

    private String askName() {
        String name = ask("Your name");
        return name.isEmpty() ? "Guest" : name;
    }

    // ---------- staff ----------

    private void manageOrders() {
        out.println("\n--- Kitchen queue ---");
        kitchen.getQueue().forEach(out::println);
        List<Order> active = desk.activeOrders();
        if (active.isEmpty()) {
            out.println("No active orders.");
            return;
        }
        out.println("--- Active orders ---");
        for (int i = 0; i < active.size(); i++) {
            Order order = active.get(i);
            out.println((i + 1) + ". #" + order.getNumber() + " " + order.getCustomerName() + " " + order.getStatus());
        }
        int choice = askNumber("Order (0 to go back)", 0, active.size());
        if (choice == 0) {
            return;
        }
        Order order = active.get(choice - 1);
        if (askNumber("1. Next step   2. Cancel", 1, 2) == 1) {
            order.moveTo(nextStep(order.getStatus()));
            out.println("Order #" + order.getNumber() + " is now " + order.getStatus());
        } else {
            out.println(checkout.cancel(order).getMessage());
        }
    }

    private OrderStatus nextStep(OrderStatus status) {
        switch (status) {
            case PAID:      return OrderStatus.PREPARING;
            case PREPARING: return OrderStatus.READY;
            default:        return OrderStatus.COLLECTED;
        }
    }

    private void showCashierAndStock() {
        out.println("\n--- Cashier ---");
        out.println("Paid orders: " + cashier.getPaidOrders() + ", takings: " + cashier.getTakings() + " ILS");
        out.println("--- Stock ---");
        inventory.levels().forEach((ingredient, portions) -> out.println(ingredient + ": " + portions));
    }

    // ---------- input ----------

    private String ask(String question) {
        out.print(question + ": ");
        return in.nextLine().trim();
    }

    private int askNumber(String question, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(ask(question));
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Falls through to the hint below.
            }
            out.println("Please type a number from " + min + " to " + max + ".");
        }
    }

    private BigDecimal askAmount(String question) {
        while (true) {
            String text = ask(question);
            if (text.matches("\\d{1,6}(\\.\\d{1,2})?")) {
                return new BigDecimal(text);
            }
            out.println("Please type an amount such as 20 or 12.50.");
        }
    }
}
