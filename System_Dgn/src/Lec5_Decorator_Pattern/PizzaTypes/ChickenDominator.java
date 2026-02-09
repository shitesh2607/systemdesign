package Lec5_Decorator_Pattern.PizzaTypes;

import Lec5_Decorator_Pattern.BasePizza;

public class ChickenDominator implements BasePizza {

    @Override
    public String getDescription() {
        return "Chicken Dominator Pizza";
    }

    @Override
    public double getCost() {
        return 500.0;
    }
}
