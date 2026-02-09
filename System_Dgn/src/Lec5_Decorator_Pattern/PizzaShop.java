package Lec5_Decorator_Pattern;
import Lec5_Decorator_Pattern.PizzaTypes.ChickenDominator;
import Lec5_Decorator_Pattern.PizzaTypes.Farmhouse;
import Lec5_Decorator_Pattern.PizzaTypes.PlainPizza;
import Lec5_Decorator_Pattern.PizzaTypes.TandooriPaneerDelight;
import Lec5_Decorator_Pattern.Topping.ExtraCheeseTopping;
import Lec5_Decorator_Pattern.Topping.MushroomTopping;
import Lec5_Decorator_Pattern.Topping.PepperoniTopping;
import Lec5_Decorator_Pattern.Topping.VeggiesTopping;

// Step 5: Client Demonstration
public class PizzaShop {

    public static void main(String[] args) {

        System.out.println("======= Decorator Design Pattern ======");

        // Order 1: Plain Pizza
        BasePizza pizza1 = new PlainPizza();
        System.out.println("Order 1: " + pizza1.getDescription() + " = Rs." + pizza1.getCost());

        // Order 2: Plain Pizza with Extra Cheese
        BasePizza pizza2 = new ExtraCheeseTopping(new PlainPizza());
        System.out.println("Order 2: " + pizza2.getDescription() + " = Rs." + pizza2.getCost());

        // Order 3: Plain Pizza with Extra Cheese and Veggies
        BasePizza pizza3 = new VeggiesTopping(new ExtraCheeseTopping(new PlainPizza()));
        System.out.println("Order 3: " + pizza3.getDescription() + " = Rs." + pizza3.getCost());

        // Order 4: Plain Pizza with Extra Cheese and Pepperoni
        BasePizza pizza4 = new PepperoniTopping(new ExtraCheeseTopping(new PlainPizza()));
        System.out.println("Order 4: " + pizza4.getDescription() + " = Rs." + pizza4.getCost());

        // Order 5: Plain Pizza with Extra Cheese, Mushroom and Pepperoni
        BasePizza pizza5 = new MushroomTopping(
                new PepperoniTopping(
                        new ExtraCheeseTopping(
                                new PlainPizza()
                        )
                )
        );

        System.out.println("Order 5: " + pizza5.getDescription() + " = Rs." + pizza5.getCost());

        // Order 6: Farmhouse Pizza
        BasePizza pizza6 = new Farmhouse();
        System.out.println("Order 6: " + pizza6.getDescription() + " = Rs." + pizza6.getCost());

        // Order 7: Farmhouse Pizza with Extra Cheese and Mushroom
        BasePizza pizza7 = new MushroomTopping(
                new ExtraCheeseTopping(
                        new Farmhouse()
                )
        );

        System.out.println("Order 7: " + pizza7.getDescription() + " = Rs." + pizza7.getCost());

        // Order 8: Tandoori Paneer Delight Pizza
        BasePizza pizza8 = new TandooriPaneerDelight();
        System.out.println("Order 8: " + pizza8.getDescription() + " = Rs." + pizza8.getCost());

        // Order 9: Chicken Dominator
        BasePizza pizza9 = new ChickenDominator();
        System.out.println("Order 9: " + pizza9.getDescription() + " = Rs." + pizza9.getCost());

        // Order 10: Chicken Dominator with Mushroom
        BasePizza pizza10 = new MushroomTopping(
                new ChickenDominator()
        );

        System.out.println("Order 10: " + pizza10.getDescription() + " = Rs." + pizza10.getCost());
    }
}