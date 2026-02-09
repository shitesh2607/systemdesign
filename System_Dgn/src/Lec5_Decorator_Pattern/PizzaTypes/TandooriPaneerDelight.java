package Lec5_Decorator_Pattern.PizzaTypes;

import Lec5_Decorator_Pattern.BasePizza;

public class TandooriPaneerDelight implements BasePizza {
    @Override
    public double getCost() {
        return 400.0;
    }

    @Override
    public String getDescription() {
        return "Tandoori Paneer Delight Pizza";
    }
}
