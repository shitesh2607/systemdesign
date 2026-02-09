package Lec5_Decorator_Pattern.PizzaTypes;

import Lec5_Decorator_Pattern.BasePizza;

public class PlainPizza implements BasePizza {
    @Override
    public double getCost() {
        return 200.0;
    }

    @Override
    public String getDescription() {
        return "Plain Pizza";
    }
}
