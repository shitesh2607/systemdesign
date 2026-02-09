package Lec4_Factory_design_pattern.Simple_Factory;

import Lec4_Factory_design_pattern.Shape;

public class Rectangle implements Shape {

    @Override
    public void draw() {
        System.out.println("Inside the compute area of Rectangle.");
    }

    @Override
    public void computeArea() {
        System.out.println("Inside the compute area of Rectangle.");
    }
}
