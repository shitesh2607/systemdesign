package Lec1_Solid_Principle.Single_Res_Princ;


//Product class representing any item of any Ecommerce
public class Product {
    private final String name;
    private final int price;

    Product(String name, int price){
        this.name=name;
        this.price=price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
