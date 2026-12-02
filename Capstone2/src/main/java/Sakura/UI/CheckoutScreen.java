package Sakura.UI;

import Sakura.Model.Order;
import Sakura.Model.Product;
import Sakura.Services.OrderService;
import java.util.Scanner;

import static Sakura.UI.ConsoleColors.*;

public class CheckoutScreen {

    private Scanner scanner;

    public CheckoutScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayOrder(Order order) {

        System.out.println();
        System.out.println(PINK + BOLD);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");
        System.out.println("          SAKURA SUSHI HOUSE");
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(GOLD + BOLD);
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");
        System.out.println("           ORDER SUMMARY");
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println(WHITE);

        if (order.isEmpty()) {
            System.out.println("  Your order is empty.");
        } else {
            OrderService orderService = new OrderService();

            for (Product product : order.getProducts()) {
                System.out.println("  " + product.getName());
                System.out.println("  " + product.getDescription());

                System.out.println("  Price: $" +
                    product.getPrice().setScale(2,
                        java.math.RoundingMode.HALF_UP));

                System.out.println();
            }

            System.out.println(GOLD + BOLD);
            System.out.println("✿══════❀══════✿══════❀══════✿══════❀");
            System.out.println("  ORDER TOTAL: $" +
                orderService.calculateTotal(order)
                    .setScale(2, java.math.RoundingMode.HALF_UP));

            System.out.println(RESET);

        }

        System.out.println(PINK);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");
        System.out.println(RESET);
    }

    public int displayConfirmationMenu() {

        System.out.println(GOLD + BOLD);
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");
        System.out.println("         CHECKOUT OPTIONS");
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println(WHITE);
        System.out.println("  [1] Confirm & Save Receipt");
        System.out.println("  [0] Return to Order Menu");

        System.out.print("  Select an option: " + RESET);

        return scanner.nextInt();
    }
}
