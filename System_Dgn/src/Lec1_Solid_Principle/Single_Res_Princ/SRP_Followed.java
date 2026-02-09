package Lec1_Solid_Principle.Single_Res_Princ;

import java.util.ArrayList;
import java.util.List;

public class SRP_Followed {
    static void main() {

        ShoppingKart_Followed spKart=new ShoppingKart_Followed();
        spKart.addProduct(new Product("Laptop", 10000));
        spKart.addProduct(new Product("Mobile", 1000));
        spKart.addProduct(new Product("PC", 20000));spKart.addProduct(new Product("Mic", 9000));

        System.out.println(spKart.calculatePrice());

        for(Product p: spKart.getProductList()){
            System.out.println(p.getName()+"--->"+p.getPrice());
        }

        ShoppingKartInvoicePrinter shoppingKartInvoicePrinter=new ShoppingKartInvoicePrinter(spKart);

        ShoppingKartStorage spStorage=new ShoppingKartStorage(spKart);


        shoppingKartInvoicePrinter.printInvoice();
        spStorage.saveToDB();

    }
}

class ShoppingKart_Followed{
    private List<Product>productList=new ArrayList<>();
    public void addProduct(Product p){
        productList.add(p);
    }

    public List<Product> getProductList(){
        return List.copyOf(productList);
    }

    public double calculatePrice(){
        double totalPrice=0;

        for(Product p:productList){
            totalPrice+=p.getPrice();
        }
        return totalPrice;
    }
}

class ShoppingKartInvoicePrinter{
    private ShoppingKart_Followed kart;
    ShoppingKartInvoicePrinter(ShoppingKart_Followed kart){
        this.kart=kart;
    }

    public void printInvoice(){
        System.out.println("Shopping Cart Invoice: ");
        for(Product p: kart.getProductList()){
            System.out.println(p.getName()+"-->"+p.getPrice());
        }
        System.out.println("Total Amount: "+kart.calculatePrice());
    }

}

class ShoppingKartStorage{
    private ShoppingKart_Followed kart;

    ShoppingKartStorage(ShoppingKart_Followed kart){
        this.kart=kart;
    }

    public void saveToDB(){
        System.out.println("Saving products:");

        for (Product p : kart.getProductList()) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        System.out.println("Data has been saved to our DB.");
    }
}