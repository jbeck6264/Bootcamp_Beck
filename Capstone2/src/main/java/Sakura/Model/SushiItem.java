package Sakura.Model;

import Sakura.Enums.SushiType;
import Sakura.Enums.SushiSize;
import Sakura.Enums.SpecialOptions;
import Sakura.Services.PricingService;

import java.math.BigDecimal;
import java.util.ArrayList;

public class SushiItem implements Product {

    private SushiType sushiType;
    private SushiSize sushiSize;
    private SpecialOptions specialOptions;

    private ArrayList<Topping> toppings;

    public SushiItem(SushiType sushiType, SushiSize sushisize) {
        this.sushiType = sushiType;
        this.sushiSize = sushisize;
        this.specialOptions = SpecialOptions.ROLLED_SUSHI;
        this.toppings = new ArrayList<>();
    }
    public void addTopping(Topping topping){
        toppings.add(topping);
    }
    public void removeTopping(Topping topping){
        toppings.remove(topping);
    }
    public void addExtraTopping(Topping topping){
        for(Topping existingTopping : toppings){
            if(existingTopping.getName().equalsIgnoreCase(topping.getName())){
                existingTopping.setQuantity(existingTopping.getQuantity() +
                    topping.getQuantity());
                return;
            }
        }
        toppings.add(topping);
    }
    public ArrayList<Topping> getToppings(){
        return toppings;
    }

    public SushiType getSushiType() {
        return sushiType;
    }

    public SushiSize getSushisize() {
        return sushiSize;
    }

    public void setSpecialOptions(SpecialOptions specialOptions) {
        this.specialOptions = specialOptions;
    }
    public SpecialOptions getSpecialOptions() {
        return specialOptions;
    }

    @Override
    public String getName() {
        return sushiSize.toString().toLowerCase() + " "
            + sushiType.toString().replace("_", " ");
    }

    @Override
    public BigDecimal getPrice() {
        PricingService pricingService = new PricingService();

        BigDecimal total = pricingService.getSushiBasePrice(sushiSize);

        total = total.add(
            pricingService.getSpecialOptionPrice(specialOptions)
        );

        for (Topping topping : toppings) {
            total = total.add(topping.getTotalPrice());
        }

        return total;
    }

    @Override
    public String getDescription() {
        return getName() + " with " + toppings.size() + " topping choices";
    }
}
