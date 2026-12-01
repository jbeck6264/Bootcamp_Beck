
package Sakura;

import Sakura.Model.Order;
import Sakura.Services.OrderService;
import Sakura.Services.ReceiptService;
import Sakura.UI.*;

import java.util.Scanner;

public class POSApp {

    private Scanner scanner;
    private Order order;

    private HomeScreen homeScreen;
    private OrderScreen orderScreen;
    private SushiScreen sushiScreen;
    private DrinksScreen drinkScreen;
    private SideScreen sideScreen;
    private CheckoutScreen checkoutScreen;

    private OrderService orderService;
    private ReceiptService receiptService;

    public POSApp() {
        scanner = new Scanner(System.in);
        order = new Order();

        homeScreen = new HomeScreen(scanner);
        orderScreen = new OrderScreen(scanner);
        sushiScreen = new SushiScreen(scanner);
        drinkScreen = new DrinksScreen(scanner);
        sideScreen = new SideScreen(scanner);
        checkoutScreen = new CheckoutScreen(scanner);

        orderService = new OrderService();
        receiptService = new ReceiptService();
    }

    public void run() {

        boolean running = true;

        while (running) {

            int choice = homeScreen.displayMenu();

            switch (choice) {

                case 1:
                    startNewOrder();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for visiting Sakura Sushi House!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void startNewOrder() {

        order = new Order();

        boolean ordering = true;

        while (ordering) {

            int choice = orderScreen.displayMenu();

            switch (choice) {

                case 1:
                    sushiScreen.buildSushiItem(order);
                    break;

                case 2:
                    System.out.println("Drink menu coming next!");
                    break;

                case 3:
                    System.out.println("Side menu coming next!");
                    break;

                case 4:
                    checkoutScreen.displayOrder(order);
                    System.out.println("Checkout will be connected next!");
                    break;

                case 0:
                    orderService.cancelOrder(order);
                    ordering = false;
                    System.out.println("Order cancelled.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}