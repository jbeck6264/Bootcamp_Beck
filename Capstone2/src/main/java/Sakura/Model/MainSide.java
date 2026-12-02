package Sakura.Model;

import Sakura.Enums.SideType;
import Sakura.Services.PricingService;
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
        PricingService pricingService = new PricingService();

        return pricingService.getSidePrice();
    }

    @Override
    public String getDescription() {
        return "Side dish" + sideType;
    }
}
