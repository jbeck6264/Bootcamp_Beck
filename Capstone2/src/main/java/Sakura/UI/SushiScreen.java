package Sakura.UI;

import Sakura.Enums.ToppingCategory;
import Sakura.Model.SushiItem;
import Sakura.Model.Topping;
import Sakura.Services.PricingService;
import java.math.BigDecimal;
import java.util.Scanner;

import static Sakura.UI.ConsoleColors.*;

public class SushiScreen {

    private Scanner scanner;

    public SushiScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    public int displayMenu() {

        System.out.println();

        System.out.println(PINK + BOLD);
        System.out.println("     ✿══════❀══════✿══════❀══════✿");
        System.out.println("             SAKURA SUSHI HOUSE");
        System.out.println("     ✿══════❀══════✿══════❀══════✿");

        System.out.println(GOLD + BOLD);
        System.out.println("       ❀ ~ ~ ~ CUSTOM SUSHI ~ ~ ~ ❀");

        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(WHITE);
        System.out.println("  [1] California Roll");
        System.out.println("  [2] Spicy Tuna Roll");
        System.out.println("  [3] Salmon Roll");
        System.out.println("  [4] Shrimp Tempura Roll");
        System.out.println("  [0] Return to Order Menu");

        System.out.println(PINK);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.print(WHITE + "  Select sushi: " + RESET);

        return scanner.nextInt();
    }

    public int selectSize() {

        System.out.println();
        System.out.println(PINK + BOLD);
        System.out.println("    ✿  ❀  ✿  ❀  ✿  ❀  ✿");
        System.out.println("       SELECT YOUR SIZE");
        System.out.println("    ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(WHITE);
        System.out.println("  [1] Small  - 6 Pieces - $ 8.50");
        System.out.println("  [2] Medium - 8 Pieces - $10.50");
        System.out.println("  [3] Large  - 12 Pieces - $12.50");

        System.out.print("  Choose size: " + RESET);

        return scanner.nextInt();
    }

    public int displayToppingMenu() {

        System.out.println();

        System.out.println(PINK + BOLD);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");
        System.out.println("        CUSTOMIZE YOUR ROLL");
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(GOLD + BOLD);
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");
        System.out.println("            TOPPING MENU");
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println(WHITE);
        System.out.println("  [1] Regular Toppings");
        System.out.println("  [2] Meat & Protein");
        System.out.println("  [3] Premium Seafood");
        System.out.println("  [4] Sauces & Condiments");
        System.out.println("  [5] Extra Toppings");
        System.out.println("  [6] Remove Topping");
        System.out.println("  [7] Special Options");
        System.out.println("  [0] Finish Customizing");

        System.out.println(PINK);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.print(WHITE + "  Select an option: " + RESET);

        return scanner.nextInt();
    }

    public int displayRegularToppings() {

        System.out.println();
        System.out.println(PINK + BOLD + "      ❀ ~ ~ ~ REGULAR TOPPINGS ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Avocado");
        System.out.println("  [2] Cucumber");
        System.out.println("  [3] Carrots");
        System.out.println("  [4] Green Onions");
        System.out.println("  [5] Sesame Seeds");
        System.out.println("  [6] Seaweed");
        System.out.println("  [7] Cream Cheese");
        System.out.println("  [8] Jalapenos");
        System.out.println("  [9] Crispy Onions");
        System.out.println("  [0] Back");

        System.out.print(WHITE + "  Choose topping: " + RESET);

        return scanner.nextInt();
    }

    public int displayPremiumToppings() {

        System.out.println();
        System.out.println(PINK + BOLD + "    ❀ ~ ~ ~ PREMIUM SEAFOOD ~ ~ ~ ❀");

        System.out.println(GOLD + "  Additional charges apply!");

        System.out.println(WHITE);
        System.out.println("  [1] Tuna");
        System.out.println("  [2] Salmon");
        System.out.println("  [3] Shrimp");
        System.out.println("  [4] Crab");
        System.out.println("  [0] Back");

        System.out.print(WHITE + "  Choose premium topping: " + RESET);

        return scanner.nextInt();
    }

    public int displayMeatMenu() {
        System.out.println();
        System.out.println(PINK + BOLD);

        System.out.println("       ❀ ~ ~ ~ OTHER PROTEIN ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Chicken");
        System.out.println("  [2] Beef");
        System.out.println("  [3] Lamb");
        System.out.println("  [4] OX");
        System.out.println("  [5] Pork");
        System.out.println("  [6] Turkey");
        System.out.println("  [0] Back");

        System.out.print("  Choose protein: " + RESET);

        return scanner.nextInt();

    }

    public int displaySauceMenu() {

        System.out.println();

        System.out.println(PINK + BOLD);

        System.out.println("       ❀ ~ ~ ~ SAUCE & CONDIMENTS ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Spicy Mayo");
        System.out.println("  [2] Eel Sauce");
        System.out.println("  [3] Soy Sauce");
        System.out.println("  [4] Teriyaki");
        System.out.println("  [5] Wasabi");
        System.out.println("  [6] Ginger");
        System.out.println("  [7] Yum Yum Sauce");
        System.out.println("  [0] Back");

        System.out.print("  Choose sauce: " + RESET);

        return scanner.nextInt();
    }

    public int displaySpecialOptions() {

        System.out.println();

        System.out.println(PINK + BOLD);
        System.out.println("     ❀ ~ ~ ~ SPECIAL PREPARATION ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Rolled Sushi");
        System.out.println("  [2] Raw Sushi       +$2.50");
        System.out.println("  [3] Pressed Sushi +$2.00");
        System.out.println("  [0] Back");

        System.out.print("  Choose preparation: " + RESET);

        return scanner.nextInt();

    }

    public int displayExtraToppings() {

        System.out.println();
        System.out.println(PINK + BOLD + "     ❀ ~ ~ ~ EXTRA TOPPINGS ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Add Extra Portion");
        System.out.println("  [2] Add Another Topping");
        System.out.println("  [0] Back");

        System.out.print("  Select an option: " + RESET);

        return scanner.nextInt();
    }

    public int displayRemoveTopping() {

        System.out.println();
        System.out.println(PINK + BOLD + "      ❀ ~ ~ ~ REMOVE TOPPING ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Remove a Selected Topping");
        System.out.println("  [0] Back");

        System.out.print("  Select an option: " + RESET);

        return scanner.nextInt();
    }

    public int finishCustomization() {

        System.out.println();
        System.out.println(GOLD + BOLD + "      ❀ ~ ~ ~ FINISH YOUR SUSHI ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Add Sushi to Order");
        System.out.println("  [2] Continue Customizing");
        System.out.println("  [0] Cancel Sushi Item");

        System.out.print("  Select an option: " + RESET);

        return scanner.nextInt();
    }

    public void buildSushiItem(Sakura.Model.Order order) {

        int sushiChoice = displayMenu();

        if (sushiChoice == 0) {
            return;
        }

        Sakura.Enums.SushiType sushiType;

        switch (sushiChoice) {
            case 1:
                sushiType = Sakura.Enums.SushiType.CALIFORNIA_ROLL;
                break;
            case 2:
                sushiType = Sakura.Enums.SushiType.SPICY_TUNA_ROLL;
                break;
            case 3:
                sushiType = Sakura.Enums.SushiType.SALMON_ROLL;
                break;
            case 4:
                sushiType = Sakura.Enums.SushiType.SHRIMP_TEMPURA_ROLL;
                break;
            default:
                System.out.println("Invalid sushi selection.");
                return;
        }

        int sizeChoice = selectSize();

        if (sizeChoice == 0) {
            return;
        }

        Sakura.Enums.SushiSize sushiSize;

        switch (sizeChoice) {
            case 1:
                sushiSize = Sakura.Enums.SushiSize.SMALL;
                break;
            case 2:
                sushiSize = Sakura.Enums.SushiSize.MEDIUM;
                break;
            case 3:
                sushiSize = Sakura.Enums.SushiSize.LARGE;
                break;
            default:
                System.out.println("Invalid size selection.");
                return;
        }

        SushiItem sushiItem = new SushiItem(sushiType, sushiSize);

        PricingService pricingService = new PricingService();

        boolean customizing = true;

        while (customizing) {

            int choice = displayToppingMenu();

            switch (choice) {

                case 1:
                    int regularChoice = displayRegularToppings();

                    switch (regularChoice) {
                        case 1:
                            sushiItem.addTopping(new Topping(
                                "Avocado",
                                ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"), 1));
                            break;

                        case 2:
                            sushiItem.addTopping(new Topping(
                                "Cucumber", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 3:
                            sushiItem.addTopping(new Topping(
                                "Carrots", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 4:
                            sushiItem.addTopping(new Topping(
                                "Green Onions", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 5:
                            sushiItem.addTopping(new Topping(
                                "Sesame Seeds", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 6:
                            sushiItem.addTopping(new Topping(
                                "Seaweed", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 7:
                            sushiItem.addTopping(new Topping(
                                "Cream Cheese", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 8:
                            sushiItem.addTopping(new Topping(
                                "Jalapenos", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 9:
                            sushiItem.addTopping(new Topping(
                                "Crispy Onions", ToppingCategory.VEGETABLES,
                                new java.math.BigDecimal("0.00"),
                                1));
                            break;

                        case 0:
                            break;

                        default:
                            System.out.println("Invalid topping selection.");
                    }
                    break;

                case 2:
                    int meatChoice = displayMeatMenu();

                    switch (meatChoice) {
                        case 1:
                            sushiItem.addTopping(new Topping(
                                "Chicken",
                                ToppingCategory.MEAT,
                                pricingService.getProteinToppingPrice(sushiSize),
                                1
                            ));
                            break;

                        case 2:
                            sushiItem.addTopping(new Topping(
                                "Beef",
                                ToppingCategory.MEAT,
                                pricingService.getProteinToppingPrice(sushiSize),
                                1
                            ));
                            break;

                        case 3:
                            sushiItem.addTopping(new Topping(
                                "Lamb",
                                ToppingCategory.MEAT,
                                pricingService.getProteinToppingPrice(sushiSize),
                                1
                            ));
                            break;

                        case 4:
                            sushiItem.addTopping(new Topping(
                                "Ox",
                                ToppingCategory.MEAT,
                                pricingService.getProteinToppingPrice(sushiSize),
                                1
                            ));

                        case 5:
                            sushiItem.addTopping(new Topping(
                                "Pork",
                                ToppingCategory.MEAT,
                                pricingService.getProteinToppingPrice(sushiSize),
                                1
                            ));
                            break;

                        case 6:
                            sushiItem.addTopping(new Topping(
                                "Turkey",
                                ToppingCategory.MEAT,
                                pricingService.getProteinToppingPrice(sushiSize),
                                1
                            ));
                            break;

                        case 0:
                            break;

                        default:
                            System.out.println("Invalid meat selection.");
                    }
                    break;

                case 3:
                    int premiumChoice = displayPremiumToppings();

                    String seafoodName = "";

                    switch (premiumChoice) {
                        case 1: seafoodName = "Tuna"; break;
                        case 2: seafoodName = "Salmon"; break;
                        case 3: seafoodName = "Shrimp"; break;
                        case 4: seafoodName = "Crab"; break;
                        case 0: break;
                        default:
                            System.out.println("Invalid seafood selection.");
                    }

                    if (!seafoodName.isEmpty()) {
                        sushiItem.addTopping(new Topping(
                            seafoodName, ToppingCategory.SEASONAL,
                            pricingService.getProteinToppingPrice(sushiSize), 1));
                    }
                    break;

                case 4:
                    int sauceChoice = displaySauceMenu();

                    String sauceName = "";

                    switch (sauceChoice) {
                        case 1: sauceName = "Spicy Mayo"; break;
                        case 2: sauceName = "Eel Sauce"; break;
                        case 3: sauceName = "Soy Sauce"; break;
                        case 4: sauceName = "Teriyaki"; break;
                        case 5: sauceName = "Wasabi"; break;
                        case 6: sauceName = "Ginger"; break;
                        case 7: sauceName = "Yum Yum Sauce"; break;
                        case 0: break;
                        default:
                            System.out.println("Invalid sauce selection.");
                    }

                    if (!sauceName.isEmpty()) {
                        sushiItem.addTopping(new Topping(
                            sauceName, ToppingCategory.SAUCES,
                            new java.math.BigDecimal("0.00"), 1));
                    }
                    break;

                case 5:
                    if (sushiItem.getToppings().isEmpty()) {
                        System.out.println("Add a topping before requesting an extra portion.");
                    } else {
                        System.out.println("\nCURRENT TOPPINGS");

                        for (int i = 0; i < sushiItem.getToppings().size(); i++) {
                            Topping topping = sushiItem.getToppings().get(i);

                            System.out.println((i + 1) + ". "
                                + topping.getName()
                                + " (Quantity: " + topping.getQuantity() + ")");
                        }

                        System.out.print("Choose a topping for an extra portion: ");
                        int extraChoice = scanner.nextInt();

                        if (extraChoice >= 1 &&
                            extraChoice <= sushiItem.getToppings().size()) {

                            Topping selectedTopping =
                                sushiItem.getToppings().get(extraChoice - 1);

                            selectedTopping.setQuantity(
                                selectedTopping.getQuantity() + 1
                            );

                            System.out.println("Extra portion added!");
                        } else {
                            System.out.println("Invalid topping selection.");
                        }
                    }
                    break;

                case 6:
                    if (sushiItem.getToppings().isEmpty()) {
                        System.out.println("There are no toppings to remove.");
                    } else {
                        System.out.println("Current toppings:");

                        for (int i = 0; i < sushiItem.getToppings().size(); i++) {
                            System.out.println((i + 1) + ". " +
                                sushiItem.getToppings().get(i).getName());
                        }

                        System.out.println("Choose a topping number to remove:");
                        int removeChoice = scanner.nextInt();

                        if (removeChoice >= 1 &&
                            removeChoice <= sushiItem.getToppings().size()) {

                            Topping topping = sushiItem.getToppings().get(removeChoice - 1);
                            sushiItem.removeTopping(topping);

                            System.out.println("Topping removed!");
                        } else {
                            System.out.println("Invalid topping selection.");
                        }
                    }
                    break;

                case 7:
                    int specialChoice = displaySpecialOptions();

                    switch (specialChoice) {
                        case 1:
                            sushiItem.setSpecialOptions(
                                Sakura.Enums.SpecialOptions.ROLLED_SUSHI);
                            break;
                        case 2:
                            sushiItem.setSpecialOptions(
                                Sakura.Enums.SpecialOptions.RAW_SUSHI);
                            break;
                        case 3:
                            sushiItem.setSpecialOptions(
                                Sakura.Enums.SpecialOptions.PRESSED_SUSHI);
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("Invalid preparation selection.");
                    }
                    break;

                case 0:
                    customizing = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }

        order.addProduct(sushiItem);

        System.out.println();
        System.out.println(GREEN + BOLD + "Sushi added to your order!" + RESET);
        System.out.println("Item: " + sushiItem.getName());
        System.out.println("Price: $" + sushiItem.getPrice());
    }
}