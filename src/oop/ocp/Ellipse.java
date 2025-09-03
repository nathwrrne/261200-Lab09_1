package oop.ocp;

public class Ellipse extends Shape {
    private double majorAxis;
    private double minorAxis;

    public Ellipse(double majorAxis, double minorAxis) {
        this.majorAxis = majorAxis;
        this.minorAxis = minorAxis;
    }

    //find area of ellipse
    @Override
    public double calculateArea() {
        return Math.PI * majorAxis * minorAxis;
    }
}