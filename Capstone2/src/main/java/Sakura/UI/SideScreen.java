package Sakura.UI;

import java.util.Scanner;

import static Sakura.UI.ConsoleColors.*;

public class SideScreen {

    private Scanner scanner;

    public SideScreen(Scanner scanner) {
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
        System.out.println("             SIDE MENU");
        System.out.println("✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println(WHITE);
        System.out.println("  [1] Miso Soup");
        System.out.println("  [2] Dumplings");
        System.out.println("  [3] Seaweed Salad");
        System.out.println("  [4] Spring Rolls");

        System.out.println(PINK);
        System.out.println("       ✿  ❀  ✿  ❀  ✿  ❀  ✿");

        System.out.println(WHITE);
        System.out.println("  [0] Return to Order Menu");

        System.out.print("  Select a side: " + RESET);

        return scanner.nextInt();
    }
}