package Lec5_Decorator_Pattern.Topping;

import Lec3_Strategy_design_pattern.Vehicle;
import Lec5_Decorator_Pattern.BasePizza;

public class VeggiesTopping extends ToppingDecorator{

    public VeggiesTopping(BasePizza basePizza){
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription()+"+ Veggies";
    }

    @Override
    public double getCost() {
        return pizza.getCost()+40;
    }
}
