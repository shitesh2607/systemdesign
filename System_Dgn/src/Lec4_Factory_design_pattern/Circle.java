package Lec4_Factory_design_pattern;

public class Circle implements Shape{

    @Override
    public void computeArea() {
        System.out.println("Inside the compute area of Circle.");
    }

    @Override
    public void draw() {
        System.out.println("Inside the draw shape of Circle.");
    }
}
