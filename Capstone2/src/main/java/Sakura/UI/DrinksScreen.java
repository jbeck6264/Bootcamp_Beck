package Sakura.UI;

import java.util.Scanner;

import static Sakura.UI.ConsoleColors.*;

public class DrinksScreen {

    private Scanner scanner;

    public DrinksScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    public int displayMenu() {

        System.out.println();

        System.out.println(PINK + BOLD);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");
        System.out.println("          SAKURA SUSHI HOUSE");
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(GOLD + BOLD);
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");
        System.out.println("             DRINK MENU");
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println(WHITE);
        System.out.println(" ❀ ~ ~ ~ NON-ALCOHOLIC DRINKS ~ ~ ~ ❀");

        System.out.println("  [1] Water");
        System.out.println("  [2] Sprite");
        System.out.println("  [3] Coke");
        System.out.println("  [4] Diet Coke");
        System.out.println("  [5] Dr Pepper");
        System.out.println("  [6] Diet Dr Pepper");
        System.out.println("  [7] Fanta");
        System.out.println("  [8] Lemonade");
        System.out.println("  [9] Green Tea");
        System.out.println("  [10] Sweet Tea");
        System.out.println();
        System.out.println(PINK + BOLD + "  ❀ ~ ~ ~ ALCOHOLIC DRINKS - 21+ ONLY ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [11] Japanese Sake");
        System.out.println("  [12] Hot Sake");
        System.out.println("  [13] Plum Wine");
        System.out.println("  [14] Asahi Beer");
        System.out.println("  [15] Sapporo Beer");
        System.out.println("  [16] House Red Wine");
        System.out.println("  [17] House White Wine");
        System.out.println("  [18] Mango Sake Cocktail");

        System.out.println(PINK);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(WHITE);
        System.out.println("  [0] Return to Order Menu");

        System.out.print("  Select a drink: " + RESET);

        return scanner.nextInt();
    }

    public int selectSize() {

        System.out.println();
        System.out.println(GOLD + BOLD + "    ❀ ~ ~ ~ SELECT DRINK SIZE ~ ~ ~ ❀");

        System.out.println(WHITE);
        System.out.println("  [1] Small  - $3.00");
        System.out.println("  [2] Medium - $5.50");
        System.out.println("  [3] Large  - $7.00");

        System.out.print("  Choose size: " + RESET);

        return scanner.nextInt();
    }

    public boolean verifyAlcoholPurchase() {

        System.out.println();
        System.out.println(PINK + BOLD);
        System.out.println("       ❀ ~ ~ ~ ALCOHOLIC VERIFICATION ~ ~ ~ ❀");
        System.out.println(WHITE);

        System.out.println("  You must be 21 or older.");
        System.out.println("  A valid ID must be presented.");
        System.out.println();

        System.out.print("  Is the customer 21 or older? (1 Yes / 0 No): ");
        int ageConfirmed = scanner.nextInt();

        if (ageConfirmed != 1) {
            System.out.println(RED + "  Purchase denied." + RESET);
            return false;
        }

        System.out.print("  Has staff verified a valid ID? (1 Yes / 0 No): ");
        int idVerified = scanner.nextInt();

        if (idVerified != 1) {
            System.out.println(RED + "  Purchase denied. ID required." + RESET);
            return false;
        }

        System.out.println(GREEN + "  Verification approved!" + RESET);

        return true;
    }
}