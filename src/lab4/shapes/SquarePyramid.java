package lab4.shapes;

public class SquarePyramid implements Shape {
    private final double baseSide;
    private final double height;

    public SquarePyramid(double baseSide, double height) {
        this.baseSide = baseSide;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        double slantHeight = Math.sqrt((baseSide / 2.0) * (baseSide / 2.0) + height * height);
        return (baseSide * baseSide) + (2 * baseSide * slantHeight);
    }

    @Override
    public String getName() {
        return "SquarePyramid";
    }
}
