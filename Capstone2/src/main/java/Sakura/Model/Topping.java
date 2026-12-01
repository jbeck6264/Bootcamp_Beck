package Sakura.Model;

import Sakura.Enums.ToppingCategory;
import java.math.BigDecimal;

public class Topping {

    private String name;
    private ToppingCategory category;
    private BigDecimal price;
    private int quantity;

    public Topping(String name,
                   ToppingCategory category, BigDecimal price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public BigDecimal getTotalPrice(){
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
