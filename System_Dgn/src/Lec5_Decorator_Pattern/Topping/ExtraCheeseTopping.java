package Lec5_Decorator_Pattern.Topping;

import Lec5_Decorator_Pattern.BasePizza;

public class ExtraCheeseTopping extends ToppingDecorator{

    public ExtraCheeseTopping(BasePizza basePizza){
        super(basePizza);
    }

    @Override
    public double getCost() {
        return pizza.getCost()+20;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Extra Cheese";
    }
}
