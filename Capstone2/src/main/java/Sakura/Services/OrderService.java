package Sakura.Services;
import Sakura.Model.SushiItem;
import Sakura.Model.Drink;
import Sakura.Model.MainSide;
import Sakura.Model.*;

import java.math.BigDecimal;

public class OrderService {

    public void addProduct(Order order, Product product){
        order.addProduct(product);
    }

    public void removeProduct(Order order, Product product){
        order.removeProduct(product);
    }

    public boolean canCheckout(Order order) {

        boolean hasSushi = false;
        boolean hasDrinkOrSide = false;

        for (Product product : order.getProducts()) {

            if (product instanceof SushiItem) {
                hasSushi = true;
            }

            if (product instanceof Drink || product instanceof MainSide) {
                hasDrinkOrSide = true;
            }
        }

        return hasSushi || hasDrinkOrSide;
    }

    public void cancelOrder(Order order){
        order.clearOrder();
    }
    public BigDecimal calculateTotal(Order order) {

        BigDecimal total = BigDecimal.ZERO;

        for (Product product : order.getProducts()) {
            total = total.add(product.getPrice());
        }

        return total;

    }
}
