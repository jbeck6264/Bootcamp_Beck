package Sakura.UI;

import java.util.Scanner;

import static Sakura.UI.ConsoleColors.*;

public class OrderScreen {

    private Scanner scanner;

    public OrderScreen(Scanner scanner){
        this.scanner = scanner;
    }
    public int displayMenu() {

            System.out.println();

            System.out.println(PINK + BOLD);
            System.out.println("     ✿══════❀══════✿══════❀══════✿");
            System.out.println();
            System.out.println("             SAKURA SUSHI HOUSE");
            System.out.println();
            System.out.println("     ✿══════❀══════✿══════❀══════✿");

            System.out.println();
            System.out.println(GOLD + BOLD);
            System.out.println("       ❀ ~ ~ ~ YOUR ORDER ~ ~ ~ ❀");

            System.out.println(PINK);
            System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿  ❀  ✿");

            System.out.println(WHITE);
            System.out.println("       [1] Add Sushi Item");
            System.out.println("       [2] Add Drink");
            System.out.println("       [3] Add Main Side");
            System.out.println("       [4] Checkout");
            System.out.println("       [0] Cancel Order");

            System.out.println(PINK);
            System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿  ❀  ✿");

            System.out.print(WHITE + "       Select an option: " + RESET);

            return scanner.nextInt();

    }
}
