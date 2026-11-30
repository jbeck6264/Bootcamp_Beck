package Sakura.Model;

import java.util.ArrayList;

public class Order {

    private ArrayList<Product> products;

    public Order() {

        products = new ArrayList<>();
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public void removeProduct(Product product){
        products.remove(product);
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public boolean isEmpty(){
        return products.isEmpty();
    }

    public int getItemCount(){
        return products.size();
    }

    public void clearOrder(){
        products.clear();
    }
}
