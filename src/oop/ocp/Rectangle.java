package oop.ocp;

public class Rectangle extends Shape {
    private double width, height;

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public Rectangle(double width,double height){
        this.setWidth(width); //I don't recomment using this.height = height --> has no validation
        this.setHeight(height);
    }

    //find area of rectangle
    @Override
    public double calculateArea() {
        return width * height;
    }
}
