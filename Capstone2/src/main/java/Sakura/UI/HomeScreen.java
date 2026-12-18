package Sakura.UI;

import jdk.swing.interop.SwingInterOpUtils;
import javax.swing.text.StyledEditorKit;
import java.util.Scanner;
import static Sakura.UI.ConsoleColors.*;

public class HomeScreen {

    private Scanner scanner;

    public HomeScreen(Scanner scanner){
        this.scanner= scanner;
    }

    public int displayMenu(){


        System.out.println(PINK + BOLD);
        System.out.println(PINK + "  ✿══════❀══════✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println("       ███████╗ █████╗ ██╗  ██╗██╗   ██╗██████╗  █████╗");
        System.out.println("       ██╔════╝██╔══██╗██║ ██╔╝██║   ██║██╔══██╗██╔══██╗");
        System.out.println("       ███████╗███████║█████╔╝ ██║   ██║██████╔╝███████║");
        System.out.println("       ╚════██║██╔══██║██╔═██╗ ██║   ██║██╔══██╗██╔══██║");
        System.out.println("       ███████║██║  ██║██║  ██╗╚██████╔╝██║  ██║██║  ██║");
        System.out.println("       ╚══════╝╚═╝  ╚═╝╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝");

        System.out.println(PINK + "  ✿══════❀══════✿══════❀══════✿══════❀══════✿══════❀");

        System.out.println(GOLD + BOLD);
        System.out.println("              S U S H I  H O U S E");

        System.out.println(WHITE);
        System.out.println("          FRESH ROLLS • FINE FLAVORS");

        System.out.println(GOLD);
        System.out.println(PINK + "  ✿══════❀══════✿══════❀══════✿══════❀══════✿");

        System.out.println(PINK + BOLD);
        System.out.println("              MAIN MENU");

        System.out.println(WHITE);
        System.out.println("       [1] NEW ORDER");
        System.out.println("       [2] VIEW PAST RECEIPTS");
        System.out.println("       [0] EXIT");

        System.out.println(GOLD);
        System.out.println(PINK + "  ✿══════❀══════✿══════❀══════✿══════❀══════✿");


        System.out.print(WHITE + "          Select an option: " + RESET);

        return scanner.nextInt();
    }
}
