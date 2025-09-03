package oop.ocp;

public class AreaCalculator {
    public double calculateArea(Shape shape) {
        return shape.calculateArea();
    }
    // Able to work with extra data without modify this code.
    // ex. adding class triangle extends shape, then override calculateArea.

}