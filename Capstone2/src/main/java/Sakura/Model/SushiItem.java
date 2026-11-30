package Sakura.Model;

import Sakura.Enums.SushiType;
import Sakura.Enums.SushiSize;
import Sakura.Enums.SpecialOptions;

import java.math.BigDecimal;
import java.util.ArrayList;

public class SushiItem implements Product {

    private SushiType sushiType;
    private SushiSize sushisize;
    private SpecialOptions specialOptions;

    private ArrayList<Topping> toppings;

    public SushiItem(SushiType sushiType, SushiSize sushisize,
                     SpecialOptions specialOptions) {
        this.sushiType = sushiType;
        this.sushisize = sushisize;
        this.specialOptions = specialOptions;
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
        return sushisize;
    }

    public void setSpecialOptions(SpecialOptions specialOptions) {
        this.specialOptions = specialOptions;
    }

    @Override
    public String getName() {
        return sushisize + "" + sushiType;
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }

    @Override
    public String getDescription() {
        return getName() + "with" + toppings.size() + "topping choices";
    }
}
