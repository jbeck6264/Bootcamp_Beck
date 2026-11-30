package Sakura.Services;

import Sakura.Model.Order;
import Sakura.Model.Product;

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


}
