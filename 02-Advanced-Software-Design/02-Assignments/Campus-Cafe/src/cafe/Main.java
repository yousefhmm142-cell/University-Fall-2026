package cafe;

import cafe.facade.CheckoutFacade;
import cafe.facade.Inventory;
import cafe.facade.ReceiptPrinter;
import cafe.menu.CafeMenu;
import cafe.observer.CashierScreen;
import cafe.observer.KitchenScreen;
import cafe.order.OrderDesk;
import cafe.singleton.OrderNumberSequence;
import cafe.strategy.DrinkBundleDiscount;
import cafe.strategy.NoDiscount;
import cafe.strategy.StudentDiscount;
import cafe.ui.CafeConsole;
import cafe.vendor.QuickPayGateway;
import java.util.List;
import java.util.Scanner;

/** Creates the objects and connects them. This is the only class that calls getInstance(). */
public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.add("coffee", 20);
        inventory.add("tea", 15);
        inventory.add("lemon", 10);
        inventory.add("milk", 10);
        inventory.add("syrup", 10);
        inventory.add("bread", 12);
        inventory.add("cheese", 8);
        inventory.add("cake", 5);

        KitchenScreen kitchen = new KitchenScreen();
        CashierScreen cashier = new CashierScreen();
        OrderDesk desk = new OrderDesk(OrderNumberSequence.getInstance(), List.of(kitchen, cashier));
        CheckoutFacade checkout = new CheckoutFacade(inventory, new ReceiptPrinter());

        new CafeConsole(new Scanner(System.in), System.out, CafeMenu.create(),
                List.of(new NoDiscount(), new StudentDiscount(), new DrinkBundleDiscount()),
                desk, checkout, inventory, new QuickPayGateway(), kitchen, cashier).run();
    }
}
