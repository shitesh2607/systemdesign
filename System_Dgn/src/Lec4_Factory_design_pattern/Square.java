package Lec4_Factory_design_pattern;

public class Square implements Shape{
    @Override
    public void draw() {
        System.out.println("Inside the compute area of Square.");
    }

    @Override
    public void computeArea() {
        System.out.println("Inside the compute area of Square.");
    }
}
