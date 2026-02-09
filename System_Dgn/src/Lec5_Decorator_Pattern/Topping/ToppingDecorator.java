package Lec5_Decorator_Pattern.Topping;

import Lec5_Decorator_Pattern.BasePizza;

// Define the Abstract Base Decorator
public abstract class ToppingDecorator implements BasePizza {
        BasePizza pizza;
        public ToppingDecorator(BasePizza pizza) {
            this.pizza = pizza;
        }
}
