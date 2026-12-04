package Sakura.Services;

import Sakura.Model.Order;
import Sakura.Model.Product;
import Sakura.Model.SushiItem;
import Sakura.Model.Topping;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;

public class ReceiptService {

    public void saveReceipt(Order order){

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = LocalDateTime.now().format(formatter) +".txt";

        Path folder = Path.of("receipts");
        Path file = folder.resolve(fileName);

        try {
            Files.createDirectories(folder);
            FileWriter writer = new FileWriter(file.toFile());

            writer.write("       ✿  ❀  ✿  ❀  ✿  ❀  ✿\n");
            writer.write("          SAKURA SUSHI HOUSE\n");
            writer.write("       ✿  ❀  ✿  ❀  ✿  ❀  ✿\n\n");

            writer.write("          FRESH ROLLS • FINE FLAVORS\n\n");

            writer.write("   ✿══════❀══════✿══════❀══════✿\n");
            writer.write("             ORDER RECEIPT\n");
            writer.write("   ✿══════❀══════✿══════❀══════✿\n\n");

            writer.write("Date: " +
                LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("MM/dd/yyyy")) + "\n");

            writer.write("Time: " +
                LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("hh:mm a")) + "\n\n");

            writer.write("   ✿══════❀══════✿══════❀══════✿══════❀\n\n");

            BigDecimal total = BigDecimal.ZERO;

            for (Product product : order.getProducts()) {

                writer.write("✿══════❀══════✿══════❀══════✿══════❀\n");
                writer.write("ITEM: " + product.getName() + "\n");
                writer.write("DETAILS: " + product.getDescription() + "\n");
                writer.write(String.format("PRICE: $%.2f%n",
                    product.getPrice().doubleValue()));

                if (product instanceof SushiItem sushiItem) {
                    writer.write("\n");
                    writer.write("  CUSTOMIZATIONS:\n");

                    writer.write("  PREPARATION: " + sushiItem.getSpecialOptions() + "\n");

                    for (Topping topping : sushiItem.getToppings()) {
                        writer.write(String.format("    %-20s x%d%n",
                            topping.getName(),
                            topping.getQuantity()));
                    }
                }
                writer.write("\n");

                total = total.add(product.getPrice());

            }
            writer.write("\n");
            writer.write(" ✿══════❀══════✿══════❀══════✿\n");
            writer.write(String.format("          ORDER TOTAL: $%.2f%n",
                total.doubleValue()));
            writer.write("   ✿══════❀══════✿══════❀══════✿\n\n");

            writer.write("       THANK YOU FOR VISITING!\n");
            writer.write("          SAKURA SUSHI HOUSE\n");
            writer.write("       FRESH ROLLS • FINE FLAVORS\n");
            writer.write("\n  ✿══════❀══════✿══════❀══════✿\n");

            writer.close();

            System.out.println("Receipt saved: " + file);

        }catch (IOException e){
            System.out.println("Could not save receipt.");
            e.printStackTrace();

        }
    }
}
