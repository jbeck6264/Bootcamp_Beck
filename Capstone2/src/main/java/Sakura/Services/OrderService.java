package Sakura.Services;

import Sakura.Model.Order;
import Sakura.Model.Product;
import java.math.BigDecimal;

public class OrderService {

    public void addProduct(Order order, Product product){
        order.addProduct(product);
    }

    public void removeProduct(Order order, Product product){
        order.removeProduct(product);
    }

    public boolean canCheckout(Order order){
        return!order.isEmpty();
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
