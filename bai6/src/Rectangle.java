public class Rectangle {
    private double width;
    private double height;

    public Rectangle() {
        width = height = 1;
    }

    public Rectangle(double side) {
        width = height = side;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }
}
