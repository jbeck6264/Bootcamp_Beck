package Sakura.Model;

import Sakura.Enums.SideType;

import java.math.BigDecimal;

public class MainSide implements Product{

    private SideType sideType;

    public MainSide(SideType sideType){
        this.sideType = sideType;
    }
    public SideType getSideType(){
        return sideType;
    }

    @Override
    public String getName() {
        return sideType.toString();
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }

    @Override
    public String getDescription() {
        return "Side dish" + sideType;
    }
}
