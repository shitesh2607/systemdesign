package Lec4_Factory_design_pattern.Simple_Factory;

import Lec4_Factory_design_pattern.Shape;

public class Main {
    static void main() {
        ShapeType shapeType=ShapeType.RECTANGLE;
        Shape rectangleShape=ShapeFactory.createShapeInstance(shapeType);
        rectangleShape.computeArea();
        rectangleShape.draw();

        //Circle
        Shape circleShape=ShapeFactory.createShapeInstance(ShapeType.CIRCLE);
        circleShape.draw();;
        circleShape.computeArea();
    }
}
