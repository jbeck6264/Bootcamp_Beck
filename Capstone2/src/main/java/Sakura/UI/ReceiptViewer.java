package Sakura.UI;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Scanner;

import static Sakura.UI.ConsoleColors.*;

public class ReceiptViewer {

    private Scanner scanner;

    public ReceiptViewer(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayReceipts() {

        File folder = new File("receipts");

        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println(RED + "No receipts found." + RESET);
            return;
        }

        File[] receipts = folder.listFiles((dir, name) ->
            name.endsWith(".txt"));

        if (receipts == null || receipts.length == 0) {
            System.out.println(RED + "No saved receipts yet." + RESET);
            return;
        }

        System.out.println();
        System.out.println(PINK + BOLD + "        PAST RECEIPTS" + RESET);
        System.out.println(GOLD + "================================" + RESET);

        for (int i = 0; i < receipts.length; i++) {
            System.out.println(WHITE + " [" + (i + 1) + "] "
                + receipts[i].getName() + RESET);
        }

        System.out.println(PINK + " [0] Return to Main Menu" + RESET);
        System.out.print(" Select a receipt: ");

        int choice = scanner.nextInt();

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > receipts.length) {
            System.out.println(RED + "Invalid selection." + RESET);
            return;
        }

        try {
            String receipt = Files.readString(
                receipts[choice - 1].toPath());

            System.out.println();
            System.out.println(GOLD + receipt + RESET);

        } catch (IOException e) {
            System.out.println(RED + "Could not open receipt." + RESET);
        }
    }
}