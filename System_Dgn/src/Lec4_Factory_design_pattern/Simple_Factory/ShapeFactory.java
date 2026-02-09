package Lec4_Factory_design_pattern.Simple_Factory;

import Lec4_Factory_design_pattern.Circle;
import Lec4_Factory_design_pattern.Shape;
import Lec4_Factory_design_pattern.Square;

import java.lang.classfile.instruction.SwitchCase;

public class ShapeFactory {
    public static Shape createShapeInstance(ShapeType shapeType) {
        if(shapeType==null){
            return null;
        }
        return switch(shapeType){
            case CIRCLE -> new Circle();
            case SQUARE -> new Square();
            case RECTANGLE -> new Rectangle();
            default -> throw new IllegalArgumentException("Shape type doesn't exist.");
        };
    }

}
