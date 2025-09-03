package oop.ocp;

public class Main {
    public static void main(String[] args) {

        AreaCalculator calculator = new AreaCalculator();
        //Creating different shapes
        Shape rectangle = new Rectangle(6, 6);
        Shape circle = new Circle(5);
        Shape ellipse = new Ellipse(3, 6);

        System.out.println("Rectangle Area: " + calculator.calculateArea(rectangle));
        System.out.println("Circle Area: " + calculator.calculateArea(circle));
        System.out.println("Ellipse Area: " + calculator.calculateArea(ellipse));
    }
}