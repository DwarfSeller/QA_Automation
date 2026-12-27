package task2;

public class Circle implements Shape {
    private final double radius;
    private final String fillColor, borderColor;
    public Circle(double radius, String fillColor, String borderColor) {
        if (!Double.isFinite(radius) || radius <= 0) throw new IllegalArgumentException("Некорректный радиус");
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }
    public double area() { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    public double[] sides() { return new double[0]; }
    public String getName() { return "Круг"; }
    public String getFillColor() { return fillColor; }
    public String getBorderColor() { return borderColor; }
}
