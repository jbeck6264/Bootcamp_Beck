
package Sakura;

import Sakura.Model.Drink;
import Sakura.Model.MainSide;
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
    private ReceiptViewer receiptViewer;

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
        receiptViewer = new ReceiptViewer(scanner);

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

                case 2:
                    receiptViewer.displayReceipts();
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
                    addDrinkToOrder();
                    break;

                case 3:
                    addSideToOrder();
                    break;

                case 4:
                    checkoutScreen.displayOrder(order);

                    if (!orderService.canCheckout(order)) {
                        System.out.println("Your order cannot be checked out yet.");
                        break;
                    }

                    int checkoutChoice = checkoutScreen.displayConfirmationMenu();

                    if (checkoutChoice == 1) {
                        receiptService.saveReceipt(order);
                        System.out.println("Thank you for ordering at Sakura Sushi House!");
                        ordering = false;
                    } else if (checkoutChoice == 0) {
                        System.out.println("Returning to your order.");
                    } else {
                        System.out.println("Invalid option.");
                    }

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
    private void addDrinkToOrder() {

        int choice = drinkScreen.displayMenu();

        if (choice == 0) {
            return;
        }

        Sakura.Enums.DrinkFlavor flavor;

        switch (choice) {
            case 1: flavor = Sakura.Enums.DrinkFlavor.WATER; break;
            case 2: flavor = Sakura.Enums.DrinkFlavor.SPRITE; break;
            case 3: flavor = Sakura.Enums.DrinkFlavor.COKE; break;
            case 4: flavor = Sakura.Enums.DrinkFlavor.DIET_COKE; break;
            case 5: flavor = Sakura.Enums.DrinkFlavor.DR_PEPPER; break;
            case 6: flavor = Sakura.Enums.DrinkFlavor.DIET_DRPEPPER; break;
            case 7: flavor = Sakura.Enums.DrinkFlavor.FANTA; break;
            case 8: flavor = Sakura.Enums.DrinkFlavor.LEMONADE; break;
            case 9: flavor = Sakura.Enums.DrinkFlavor.GREEN_TEA; break;
            case 10: flavor = Sakura.Enums.DrinkFlavor.SWEET_TEA; break;

            case 11: flavor = Sakura.Enums.DrinkFlavor.SAKE; break;
            case 12: flavor = Sakura.Enums.DrinkFlavor.HOT_SAKE; break;
            case 13: flavor = Sakura.Enums.DrinkFlavor.PLUM_WINE; break;
            case 14: flavor = Sakura.Enums.DrinkFlavor.JAPANESE_BEER; break;
            case 15: flavor = Sakura.Enums.DrinkFlavor.ASAHI_BEER; break;
            case 16: flavor = Sakura.Enums.DrinkFlavor.HOUSE_RED_WINE; break;
            case 17: flavor = Sakura.Enums.DrinkFlavor.HOUSE_WHITE_WINE; break;
            case 18: flavor = Sakura.Enums.DrinkFlavor.MANGO_SAKE_COCKTAIL; break;

            default:
                System.out.println("Invalid drink selection.");
                return;
        }

        boolean alcoholic = choice >= 11;

        if (alcoholic && !drinkScreen.verifyAlcoholPurchase()) {
            return;
        }

        int sizeChoice = drinkScreen.selectSize();

        Sakura.Enums.DrinkSize size;

        switch (sizeChoice) {
            case 1: size = Sakura.Enums.DrinkSize.SMALL; break;
            case 2: size = Sakura.Enums.DrinkSize.MEDIUM; break;
            case 3: size = Sakura.Enums.DrinkSize.LARGE; break;
            default:
                System.out.println("Invalid size.");
                return;
        }

        Sakura.Enums.DrinkCategory category = alcoholic
            ? Sakura.Enums.DrinkCategory.ALCOHOLIC
            : Sakura.Enums.DrinkCategory.NON_ALCOHOLIC;

        Drink drink = new Drink(category, size, flavor);
        orderService.addProduct(order, drink);

        System.out.println("Drink added to your order!");
        System.out.println("Price: $" + drink.getPrice());
    }

    private void addSideToOrder() {

        int choice = sideScreen.displayMenu();

        Sakura.Enums.SideType sideType;

        switch (choice) {
            case 1:
                sideType = Sakura.Enums.SideType.MISO_SOUP;
                break;
            case 2:
                sideType = Sakura.Enums.SideType.DUMPLINGS;
                break;
            case 3:
                sideType = Sakura.Enums.SideType.SEAWEED_SALAD;
                break;
            case 4:
                sideType = Sakura.Enums.SideType.SPRING_ROLLS;
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid side selection.");
                return;
        }

        MainSide side = new MainSide(sideType);
        orderService.addProduct(order, side);

        System.out.println("Side added to your order!");
        System.out.println("Price: $" + side.getPrice());
    }

}
