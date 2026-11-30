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

            writer.write("================================\n");
            writer.write("        SAKURA SUSHI HOUSE\n");
            writer.write("================================\n\n");

            BigDecimal total = BigDecimal.ZERO;

            for (Product product : order.getProducts()) {

                writer.write(product.getName() + "\n");
                writer.write(product.getDescription() + "\n");
                writer.write("Price: $" + product.getPrice() + "\n");

                if (product instanceof SushiItem sushiItem) {
                    writer.write("Toppings:\n");

                    for (Topping topping : sushiItem.getToppings()) {
                        writer.write(" - " + topping.getName()
                            + " x" + topping.getQuantity() + "\n");

                    }
                }
                writer.write("\n");

                total = total.add(product.getPrice());

            }
            writer.write("------------------------------------\n");
            writer.write("Total: $" + total + "\n");
            writer.write("====================================\n");
            writer.write("        Thank You For Visiting!\n");

            writer.close();

            System.out.println("Receipt saved: " + file);

        }catch (IOException e){
            System.out.println("Could not save receipt.");
            e.printStackTrace();

        }
    }
}
