package Sakura.Services;

import Sakura.Model.*;

import Sakura.Enums.SushiSize;
import Sakura.Enums.SpecialOptions;
import Sakura.Enums.DrinkSize;

import java.math.BigDecimal;

public class PricingService {

    public BigDecimal getSushiBasePrice(SushiSize size){
        switch (size){
            case SMALL : return new BigDecimal("8.50");
            case MEDIUM : return new BigDecimal("10.50");
            case LARGE : return new BigDecimal("12.50");
            default :
                return BigDecimal.ZERO;
        }
    }
    public BigDecimal getProteinToppingPrice(SushiSize size) {

        switch (size) {
            case SMALL:
                return new BigDecimal("1.50");

            case MEDIUM:
                return new BigDecimal("2.00");

            case LARGE:
                return new BigDecimal("2.50");

            default:
                return BigDecimal.ZERO;
        }
    }

    public BigDecimal getSpecialOptionPrice(SpecialOptions option){

        switch(option){
            case RAW_SUSHI : return new BigDecimal("2.50");

            case PRESSED_SUSHI : return new BigDecimal("2.50");

            case ROLLED_SUSHI: return new BigDecimal("2.50");

            default:
                return BigDecimal.ZERO;
        }
    }

    public BigDecimal getToppingPrice(Topping topping){
        return topping.getTotalPrice();

    }

    public BigDecimal getDrinkBasePrice(DrinkSize size){
        switch (size){
            case SMALL :
                return new BigDecimal("2.00");
            case MEDIUM :
                return new BigDecimal("3.00");
            case LARGE :
                return new BigDecimal("4.00");
            default :
                return BigDecimal.ZERO;

        }
    }

    public BigDecimal getSidePrice(){
        return new BigDecimal("3.50");
    }

}