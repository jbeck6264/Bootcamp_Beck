package Sakura.Model;

import Sakura.Enums.DrinkCategory;
import Sakura.Enums.DrinkFlavor;
import Sakura.Enums.DrinkSize;
import Sakura.Services.PricingService;

import java.math.BigDecimal;

public class Drink implements Product {

    private DrinkFlavor flavor;
    private DrinkSize size;
    private DrinkCategory category;

    public Drink(DrinkCategory category, DrinkSize size, DrinkFlavor flavor) {
        this.category = category;
        this.size = size;
        this.flavor = flavor;
    }

    public DrinkFlavor getFlavor() {
        return flavor;
    }

    public DrinkSize getSize() {
        return size;
    }

    public DrinkCategory getCategory() {
        return category;
    }

    @Override
    public String getName() {
        return size + "" + flavor;
    }

    @Override
    public BigDecimal getPrice() {
        PricingService pricingService = new PricingService();

        return pricingService.getDrinkBasePrice(size);
    }

    @Override
    public String getDescription() {
        return getName() + " ("+ category + ")";
    }
    public boolean isAlcoholic(){
        return category == DrinkCategory.ALCOHOLIC;
    }
}
