package Lec1_Solid_Principle.Single_Res_Princ;
import java.util.ArrayList;
import java.util.List;


//Product class representing any item of any Ecommerce
public class SRP_Violation {
    static void main() {
        ShoppingKart kart=new ShoppingKart();

        kart.addProduct(new Product("Laptop", 10000));
        kart.addProduct(new Product("Mobile", 1000));
        kart.addProduct(new Product("PC", 20000));
        kart.addProduct(new Product("Mic", 5000));

        System.out.println("Total Price: "+kart.calculatePrice());
        kart.printInvoice();
        kart.saveToDB();

    }
}



//Violating SRP: ShoppingKart is handling multiple responsibility
class ShoppingKart{
    private List<Product> productList=new ArrayList<>();

    public void addProduct(Product product){
        this.productList.add(product);
    }

    public List<Product>getProductList(){
        return productList;
    }

    //1. Calculate Price in kart
    public double calculatePrice(){
        double total=0;
        for(Product p:productList){
            total+=p.getPrice();
        }
        return total;
    }
    //2: Violating SRP: Print invoice( Should be in separate class)
    public void printInvoice(){
        System.out.println("Shopping Cart Invoice: ");
        for(Product p: productList){
            System.out.println(p.getName()+"-->"+p.getPrice());
        }
        System.out.println("Total Amount: "+calculatePrice());
    }

    //3.Violating SRP - Saves to DB ( should be separate class)
    public void saveToDB(){
        System.out.println("Data has been saved in our DB.");
    }

}
